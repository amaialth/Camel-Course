package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ProductTest {

    @Value("${local.server.port}") int port;

    @Test
    void knownProductHasAPrice() throws Exception {
        HttpResponse<String> answer = get("/products/lamp");
        assertEquals(200, answer.statusCode());
        assertEquals("{\"price\": 40}", answer.body());
    }

    @Test
    void unknownProductIsNotFound() throws Exception {
        HttpResponse<String> answer = get("/products/sofa");
        assertEquals(404, answer.statusCode());
        assertEquals("{\"error\": \"no such product\"}", answer.body());
    }

    private HttpResponse<String> get(String path) throws Exception {
        HttpRequest request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + path)).build();
        return HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
    }
}
