package com.example;

import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class HelloApplication {

    public static void main(String[] args) throws Exception {
        int port = 9000;

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/", exchange -> {
            String response = "Hello World from Java Buildpack 🚀";
            byte[] bytes = response.getBytes(StandardCharsets.UTF_8);

            exchange.sendResponseHeaders(200, bytes.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }

            exchange.close(); // ✅ THIS LINE FIXES THE ISSUE
        });

        server.start();
        System.out.println("Server started on port " + port);
    }
}
