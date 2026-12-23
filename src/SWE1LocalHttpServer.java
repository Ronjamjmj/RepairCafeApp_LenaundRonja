import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.BindException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Level;
import java.util.logging.Logger;

import static java.nio.charset.StandardCharsets.ISO_8859_1;
import static java.nio.charset.StandardCharsets.US_ASCII;
import static java.nio.charset.StandardCharsets.UTF_8;
import static java.nio.file.LinkOption.NOFOLLOW_LINKS;

public final class SWE1LocalHttpServer {
    private static final Logger LOGGER = Logger.getLogger(SWE1LocalHttpServer.class.getName());
    private static final String HOST = "127.0.0.1";
    private static final int PORT = 8080;
    private static final String AUTHORITY = HOST + ":" + PORT;
    private static final String ORIGIN = "http://" + AUTHORITY;
    private static final int MAX_FORM_BYTES = 4096;
    private static final int TEST_THREAD_POOL_SIZE = 400;
    private static final int HTTP_BACKLOG_SIZE = 400;
    private static final String TEXT = "text/plain; charset=UTF-8";
    private static final Map<String, String> STATIC_TYPES = Map.ofEntries(
            Map.entry("html", "text/html; charset=UTF-8"),
            Map.entry("htm", "text/html; charset=UTF-8"),
            Map.entry("css", "text/css; charset=UTF-8"),
            Map.entry("js", "text/javascript; charset=UTF-8"),
            Map.entry("mjs", "text/javascript; charset=UTF-8"),
            Map.entry("png", "image/png"),
            Map.entry("jpg", "image/jpeg"),
            Map.entry("jpeg", "image/jpeg"),
            Map.entry("gif", "image/gif"),
            Map.entry("svg", "image/svg+xml"),
            Map.entry("webp", "image/webp"),
            Map.entry("ico", "image/x-icon"),
            Map.entry("avif", "image/avif"),
            Map.entry("bmp", "image/bmp"));

    @FunctionalInterface
    public interface Endpoint {
        Reply handle(Map<String, String> fields);
    }

    public record Reply(int status, String text, String contentType) {
        public Reply(int status, String text) {
            this(status, text, TEXT);
        }
    }

    private final Map<String, Map<String, Endpoint>> routes = new HashMap<>();

    // Routen vor start() eintragen. Derselbe Pfad darf GET und POST anbieten.
    public void route(String method, String path, Endpoint endpoint) {
        if (!(method.equals("GET") || method.equals("POST"))
                || !path.matches("/api(?:/[a-zA-Z0-9_.-]+)+")) {
            throw new IllegalArgumentException("Erwartet: GET oder POST und ein Pfad wie /api/echo.");
        }
        Map<String, Endpoint> methods = routes.computeIfAbsent(path, _ -> new LinkedHashMap<>());
        if (methods.putIfAbsent(method, endpoint) != null) {
            throw new IllegalArgumentException("Route bereits registriert: " + method + " " + path);
        }
    }

    public void start() throws IOException {
        Path prototype = Path.of("prototype").toAbsolutePath();
        if (!Files.isDirectory(prototype, NOFOLLOW_LINKS)) {
            throw new IOException("prototype/ fehlt oder ist ein Symlink. "
                    + "Starten Sie aus dem Repository-Wurzelverzeichnis.");
        }
        Path root = prototype.toRealPath();
        HttpServer server;
        try {
            server = HttpServer.create(
                    new InetSocketAddress(HOST, PORT),
                    HTTP_BACKLOG_SIZE);
        } catch (BindException problem) {
            throw new IOException(ORIGIN + " ist bereits belegt. Stoppen Sie den Prozess am Port "
                    + PORT + " und starten Sie erneut.", problem);
        }
        ExecutorService requestExecutor = Executors.newFixedThreadPool(TEST_THREAD_POOL_SIZE);
        server.setExecutor(requestExecutor);
        server.createContext("/", exchange -> serve(exchange, root));
        server.start();
        System.out.println("Browser öffnen: " + ORIGIN + "/");
    }

    private void serve(HttpExchange exchange, Path root) throws IOException {
        try (exchange) {
            exchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
            String origin = exchange.getRequestHeaders().getFirst("Origin");
            if (!AUTHORITY.equals(exchange.getRequestHeaders().getFirst("Host"))
                    || (origin != null && !ORIGIN.equals(origin))) {
                send(exchange, new Reply(403, "Verwenden Sie " + ORIGIN + "/."));
                return;
            }
            String path = exchange.getRequestURI().getPath();
            if (path == null) {
                send(exchange, new Reply(400, "Ungültiger Anfragepfad."));
            } else if (path.equals("/api") || path.startsWith("/api/")) {
                serveApi(exchange);
            } else if (exchange.getRequestMethod().equals("GET")) {
                serveFile(exchange, root, path);
            } else {
                methodNotAllowed(exchange, "GET");
            }
        }
    }

    private void serveApi(HttpExchange exchange) throws IOException {
        exchange.getResponseHeaders().set("Cache-Control", "no-store");
        Map<String, Endpoint> methods = routes.get(exchange.getRequestURI().getRawPath());
        if (methods == null) {
            send(exchange, new Reply(404, "API-Pfad nicht gefunden."));
            return;
        }
        String method = exchange.getRequestMethod();
        Endpoint endpoint = methods.get(method);
        if (endpoint == null) {
            methodNotAllowed(exchange, String.join(", ", methods.keySet()));
            return;
        }

        String query = exchange.getRequestURI().getRawQuery();
        Map<String, String> fields;
        try {
            if (method.equals("POST")) {
                String type = exchange.getRequestHeaders().getFirst("Content-Type");
                if (type == null || !type.strip().matches(
                        "(?i)application/x-www-form-urlencoded(?:\\s*;\\s*charset\\s*=\\s*(?:UTF-8|\"UTF-8\"))?")) {
                    send(exchange, new Reply(415, "Erwartet: application/x-www-form-urlencoded mit UTF-8."));
                    return;
                }
                if (query != null) {
                    send(exchange, new Reply(400, "POST-Felder gehören in den Anfragekörper."));
                    return;
                }
                byte[] body = exchange.getRequestBody().readNBytes(MAX_FORM_BYTES + 1);
                if (body.length > MAX_FORM_BYTES) {
                    send(exchange, new Reply(413, "Formular ist zu groß."));
                    return;
                }
                fields = parseForm(US_ASCII.newDecoder().decode(ByteBuffer.wrap(body)).toString());
            } else {
                if (query != null && query.length() > MAX_FORM_BYTES) {
                    send(exchange, new Reply(414, "URL-Parameter sind zu lang."));
                    return;
                }
                fields = parseForm(query);
            }
        } catch (IllegalArgumentException | CharacterCodingException invalidForm) {
            send(exchange, new Reply(400, "Ungültige Formularfelder oder UTF-8-Kodierung."));
            return;
        }

        Reply reply;
        try {
            reply = endpoint.handle(fields);
        } catch (RuntimeException error) {
            LOGGER.log(Level.SEVERE, "Fehler beim Verarbeiten einer API-Anfrage.", error);
            reply = new Reply(500, "Interner Serverfehler.");
        }
        send(exchange, reply);
    }

    private static Map<String, String> parseForm(String form) throws CharacterCodingException {
        if (form == null || form.isEmpty()) {
            return Map.of();
        }
        if (!US_ASCII.newEncoder().canEncode(form)) {
            throw new IllegalArgumentException("Formulardaten müssen URL-kodiert sein.");
        }
        Map<String, String> fields = new HashMap<>();
        for (String pair : form.split("&", -1)) {
            int equals = pair.indexOf('=');
            if (equals < 1) {
                throw new IllegalArgumentException("Feldname oder Gleichheitszeichen fehlt.");
            }
            String name = decode(pair.substring(0, equals));
            String value = decode(pair.substring(equals + 1));
            if (fields.putIfAbsent(name, value) != null) {
                throw new IllegalArgumentException("Feldname ist doppelt.");
            }
        }
        return fields;
    }

    private static String decode(String encoded) throws CharacterCodingException {
        // URLSearchParams sendet ASCII. ISO-8859-1 erhält die Bytes der %-Sequenzen
        // bis zur strikten UTF-8-Prüfung, die ungültige Bytes als Fehler behandelt.
        byte[] bytes = URLDecoder.decode(encoded, ISO_8859_1).getBytes(ISO_8859_1);
        return UTF_8.newDecoder().decode(ByteBuffer.wrap(bytes)).toString();
    }

    private static void serveFile(HttpExchange exchange, Path root, String path) throws IOException {
        Path file = resolveFile(root, path);
        if (file != null) {
            String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
            String type = STATIC_TYPES.get(name.substring(name.lastIndexOf('.') + 1));
            if (type != null && name.contains(".")) {
                exchange.getResponseHeaders().set("Content-Type", type);
                exchange.sendResponseHeaders(200, 0);
                Files.copy(file, exchange.getResponseBody());
                return;
            }
        }
        send(exchange, new Reply(404, "Datei nicht gefunden."));
    }

    private static Path resolveFile(Path root, String path) {
        if (!path.startsWith("/") || path.startsWith("//") || path.contains("\\")) {
            return null;
        }
        try {
            Path relative = Path.of(path.equals("/") ? "index.html" : path.substring(1));
            for (Path segment : relative) {
                if (segment.toString().equals("..") || segment.toString().equals(".")) {
                    return null;
                }
            }
            Path candidate = root.resolve(relative).normalize();
            if (!candidate.startsWith(root)) {
                return null;
            }
            Path realFile = candidate.toRealPath();
            return realFile.startsWith(root) && Files.isRegularFile(realFile) ? realFile : null;
        } catch (IOException | InvalidPathException missingOrInvalid) {
            return null;
        }
    }

    private static void methodNotAllowed(HttpExchange exchange, String allowed) throws IOException {
        exchange.getResponseHeaders().set("Allow", allowed);
        send(exchange, new Reply(405, "HTTP-Methode nicht erlaubt."));
    }

    private static void send(HttpExchange exchange, Reply reply) throws IOException {
        byte[] body = reply.text().getBytes(UTF_8);
        boolean hasBody = body.length > 0 && !exchange.getRequestMethod().equals("HEAD");
        exchange.getResponseHeaders().set("Content-Type",
                reply.contentType() == null ? TEXT : reply.contentType());
        exchange.sendResponseHeaders(reply.status(), hasBody ? body.length : -1);
        if (hasBody) {
            exchange.getResponseBody().write(body);
        }
    }
}
