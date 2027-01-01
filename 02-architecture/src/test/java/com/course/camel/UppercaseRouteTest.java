package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.camel.CamelContext;
import org.apache.camel.support.DefaultExchange;
import com.course.camel.routes.UppercaseProcessor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "camel.main.run-controller=false")
class UppercaseRouteTest {

    @Autowired CamelContext context;
    @Autowired UppercaseProcessor processor;

    @Test
    void contextHoldsOneRouteAndTwoEndpoints() {
        assertEquals(1, context.getRoutes().size());
        assertEquals(2, context.getEndpoints().size());
    }

    @Test
    void processorChangesTheBody() {
        var exchange = new DefaultExchange(context);
        exchange.getMessage().setBody("order 1001");
        processor.process(exchange);
        assertEquals("ORDER 1001", exchange.getMessage().getBody(String.class));
    }
}
