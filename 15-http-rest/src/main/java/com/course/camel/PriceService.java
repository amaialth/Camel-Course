package com.course.camel;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.util.Map;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** A small web service on port 9090. It plays the other team. */
@Configuration
public class PriceService {

    static final Map<String, Integer> PRICES = Map.of("/prices/lamp", 40, "/prices/desk", 200);

    @Bean(destroyMethod = "")
    HttpServer priceServer() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 9090), 0);
        server.createContext("/", call -> {
            String path = call.getRequestURI().getPath();
            Integer price = PRICES.get(path);
            int status = price == null ? 404 : 200;
            String answer = price == null ? "{\"error\": \"no such product\"}" : "{\"price\": " + price + "}";
            LoggerFactory.getLogger("price service").info("{} {} -> {}", call.getRequestMethod(), path, status);
            call.getResponseHeaders().set("Content-Type", "application/json");
            call.sendResponseHeaders(status, answer.length());
            call.getResponseBody().write(answer.getBytes());
            call.close();
        });
        server.start();
        return server;
    }
}
