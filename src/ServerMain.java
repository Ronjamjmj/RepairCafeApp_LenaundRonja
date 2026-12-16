import java.io.IOException;

public final class ServerMain {
    private ServerMain() { }

    static void main(String[] args) throws IOException {
        if (args.length > 0) {
            throw new IllegalArgumentException("ServerMain akzeptiert keine Argumente.");
        }

        SWE1LocalHttpServer server = new SWE1LocalHttpServer();

        server.route("GET", "/api/ping", fields -> {
            if (!fields.isEmpty()) {
                return new SWE1LocalHttpServer.Reply(400, "Diese Route akzeptiert keine Parameter.");
            }
            return new SWE1LocalHttpServer.Reply(200, "bereit");
        });

        server.start();
    }
}