package org.example.securitydemo;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public final class SecurityDemoApp {
    private SecurityDemoApp() {
    }

    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", port), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            int status = statusFor(path);
            byte[] body = responseFor(path).getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
            exchange.sendResponseHeaders(status, body.length);
            try (var responseBody = exchange.getResponseBody()) {
                responseBody.write(body);
            }
        });
        server.start();
        System.out.println("Sample app listening on port " + port);
    }

    static int statusFor(String path) {
        return "/".equals(path) || "/health".equals(path) ? 200 : 404;
    }

    static String responseFor(String path) {
        if ("/".equals(path)) {
            return "Jenkins security automation sample";
        }
        if ("/health".equals(path)) {
            return "ok";
        }
        return "not found";
    }
}
