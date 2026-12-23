import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class GoogleOAuthKalenderanbindung implements IKalenderanbindung {
    private static final String AUTHORIZATION_ENDPOINT =
            "https://accounts.google.com/o/oauth2/v2/auth";
    private static final String TOKEN_ENDPOINT =
            "https://oauth2.googleapis.com/token";
    private static final String EVENTS_ENDPOINT =
            "https://www.googleapis.com/calendar/v3/calendars/primary/events";
    private static final DateTimeFormatter ISO_LOCAL =
            DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    private final String clientId;
    private final String clientSecret;
    private final String redirectUri;
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private volatile String accessToken;
    private volatile String refreshToken;
    private volatile String oauthState;
    private volatile Reparaturanfrage letzteAnfrage;
    private volatile Diagnosetermin letzterTermin;

    public GoogleOAuthKalenderanbindung() {
        this(
                System.getenv("GOOGLE_CLIENT_ID"),
                System.getenv("GOOGLE_CLIENT_SECRET"),
                System.getenv("GOOGLE_REDIRECT_URI") == null
                        ? "http://127.0.0.1:8080/api/google/calendar/callback"
                        : System.getenv("GOOGLE_REDIRECT_URI"));
    }

    public GoogleOAuthKalenderanbindung(
            String clientId,
            String clientSecret,
            String redirectUri) {
        this.clientId = clientId;
        this.clientSecret = clientSecret;
        this.redirectUri = Objects.requireNonNull(redirectUri);
    }

    public boolean istKonfiguriert() {
        return clientId != null && !clientId.isBlank()
                && clientSecret != null && !clientSecret.isBlank();
    }

    public boolean istAutorisiert() {
        return accessToken != null && !accessToken.isBlank();
    }

    public String erzeugeAutorisierungsUrl() {
        if (!istKonfiguriert()) {
            throw new IllegalStateException(
                    "GOOGLE_CLIENT_ID und GOOGLE_CLIENT_SECRET sind nicht konfiguriert.");
        }
        oauthState = UUID.randomUUID().toString();
        String form = "client_id=" + encode(clientId)
                + "&redirect_uri=" + encode(redirectUri)
                + "&response_type=code"
                + "&scope=" + encode("https://www.googleapis.com/auth/calendar.events")
                + "&access_type=offline"
                + "&include_granted_scopes=true"
                + "&prompt=consent"
                + "&state=" + encode(oauthState);
        return AUTHORIZATION_ENDPOINT + "?" + form;
    }

    public void verarbeiteCallback(String code, String state) {
        if (oauthState == null || !oauthState.equals(state)) {
            throw new IllegalArgumentException("OAuth-State ist ungueltig.");
        }
        if (!istKonfiguriert()) {
            throw new IllegalStateException(
                    "GOOGLE_CLIENT_ID und GOOGLE_CLIENT_SECRET sind nicht konfiguriert.");
        }

        String form = "code=" + encode(code)
                + "&client_id=" + encode(clientId)
                + "&client_secret=" + encode(clientSecret)
                + "&redirect_uri=" + encode(redirectUri)
                + "&grant_type=authorization_code";
        HttpRequest request = HttpRequest.newBuilder(URI.create(TOKEN_ENDPOINT))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(form))
                .build();
        try {
            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                throw new IllegalStateException(
                        "Google-Tokenantwort: HTTP " + response.statusCode());
            }
            accessToken = leseJsonString(response.body(), "access_token");
            String neuesRefreshToken = leseOptionalJsonString(response.body(), "refresh_token");
            if (neuesRefreshToken != null) {
                refreshToken = neuesRefreshToken;
            }
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("OAuth-Anfrage wurde unterbrochen.", interrupted);
        } catch (java.io.IOException problem) {
            throw new IllegalStateException("OAuth-Anfrage ist fehlgeschlagen.", problem);
        }
    }

    @Override
    public synchronized void terminEintragen(
            Reparaturanfrage anfrage,
            Diagnosetermin termin) {
        Objects.requireNonNull(anfrage);
        Objects.requireNonNull(termin);
        letzteAnfrage = anfrage;
        letzterTermin = termin;
        if (!istAutorisiert()) {
            System.out.println("Google-Kalender: Noch nicht autorisiert; "
                    + "iCal-Einladung kann erstellt werden.");
            return;
        }

        String json = "{"
                + "\"summary\":\"Diagnosetermin - Anfrage " + escapeJson(anfrage.getAnfrageId()) + "\","
                + "\"description\":\"Repair-Cafe Diagnosetermin\","
                + "\"start\":{\"dateTime\":\"" + termin.getZeitpunkt().format(ISO_LOCAL) + "\"},"
                + "\"end\":{\"dateTime\":\"" + termin.getZeitpunkt().plusHours(1).format(ISO_LOCAL) + "\"}"
                + "}";
        HttpRequest request = HttpRequest.newBuilder(URI.create(EVENTS_ENDPOINT))
                .header("Authorization", "Bearer " + accessToken)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        try {
            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                throw new IllegalStateException(
                        "Google-Calendarantwort: HTTP " + response.statusCode());
            }
            System.out.println("Google-Kalender: Termin eingetragen.");
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Kalenderanfrage wurde unterbrochen.", interrupted);
        } catch (java.io.IOException problem) {
            throw new IllegalStateException("Kalenderanfrage ist fehlgeschlagen.", problem);
        }
    }

    public String erzeugeICalEinladung() {
        if (letzteAnfrage == null || letzterTermin == null) {
            throw new IllegalStateException("Noch keine gebuchte Terminbuchung vorhanden.");
        }
        String start = letzterTermin.getZeitpunkt().format(
                DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss"));
        String ende = letzterTermin.getZeitpunkt().plusHours(1).format(
                DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss"));
        String id = letzteAnfrage.getAnfrageId();
        return "BEGIN:VCALENDAR\r\n"
                + "VERSION:2.0\r\n"
                + "PRODID:-//RepairCafe//Diagnosetermin//DE\r\n"
                + "CALSCALE:GREGORIAN\r\n"
                + "METHOD:PUBLISH\r\n"
                + "BEGIN:VEVENT\r\n"
                + "UID:" + id + "-" + start + "@repaircafe.local\r\n"
                + "DTSTAMP:" + start + "Z\r\n"
                + "DTSTART:" + start + "\r\n"
                + "DTEND:" + ende + "\r\n"
                + "SUMMARY:Diagnosetermin - Anfrage " + id + "\r\n"
                + "DESCRIPTION:Repair-Cafe Diagnosetermin bei "
                + letzterTermin.getHelfer().getName() + "\r\n"
                + "END:VEVENT\r\n"
                + "END:VCALENDAR\r\n";
    }

    public String getRefreshTokenForTest() {
        return refreshToken;
    }

    private static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }

    private static String leseJsonString(String json, String key) {
        String value = leseOptionalJsonString(json, key);
        if (value == null) {
            throw new IllegalStateException("JSON-Feld fehlt: " + key);
        }
        return value;
    }

    private static String leseOptionalJsonString(String json, String key) {
        Pattern pattern = Pattern.compile("\"" + Pattern.quote(key)
                + "\"\\s*:\\s*\"([^\"]*)\"");
        Matcher matcher = pattern.matcher(json);
        return matcher.find() ? matcher.group(1) : null;
    }

    private static String escapeJson(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
