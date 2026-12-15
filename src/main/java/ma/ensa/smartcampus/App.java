package ma.ensa.smartcampus;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class App {

    public static int availableSeats(int capacity, int reserved) {
        if (reserved < 0 || reserved > capacity) {
            throw new IllegalArgumentException("Invalid reservation count");
        }
        return capacity - reserved;
    }

    private static void respond(com.sun.net.httpserver.HttpExchange ex, int code, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
        ex.sendResponseHeaders(code, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }

    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        String dbHost = System.getenv().getOrDefault("DB_HOST", "not-configured");

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", ex -> respond(ex, 200,
                "SmartCampus - available seats: " + availableSeats(30, 12) + "\n"));
        server.createContext("/health", ex -> respond(ex, 200, "OK\n"));
        server.createContext("/config", ex -> respond(ex, 200, "DB_HOST=" + dbHost + "\n"));
        server.start();
        System.out.println("SmartCampus listening on port " + port);
    }
}
