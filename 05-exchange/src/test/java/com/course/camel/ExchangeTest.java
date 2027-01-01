package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.apache.camel.CamelContext;
import org.apache.camel.support.DefaultExchange;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ExchangeTest {

    @Autowired CamelContext context;

    @Test
    void headersPropertiesAndVariablesLiveInDifferentPlaces() {
        var exchange = new DefaultExchange(context);
        exchange.getMessage().setHeader("customer", "Asha");
        exchange.setProperty("priority", "high");
        exchange.setVariable("total", 1860);
        assertEquals("Asha", exchange.getMessage().getHeader("customer"));
        assertEquals("high", exchange.getProperty("priority"));
        assertEquals(1860, exchange.getVariable("total"));
        assertNotEquals("high", exchange.getMessage().getHeader("priority"));
    }
}
