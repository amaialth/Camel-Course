package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.camel.CamelContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;

@SpringBootTest(webEnvironment = WebEnvironment.DEFINED_PORT)
class PriceRouteTest {

    @Autowired CamelContext context;

    @Test
    void theRouteUsesThreeComponents() throws Exception {
        assertTrue(context.getComponentNames().containsAll(java.util.List.of("timer", "http", "file")));
        String json = context.createProducerTemplate().requestBody("http://localhost:8080/prices", null, String.class);
        assertEquals("{\"laptop\": 900, \"mouse\": 20}", json);
    }
}
