package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.apache.camel.ProducerTemplate;
import org.apache.camel.CamelContext;
import org.apache.camel.builder.RouteBuilder;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "camel.main.run-controller=false")
class FailoverTest {
    @Autowired CamelContext camel;
    @Autowired ProducerTemplate template;

    @Test
    void failoverSavesEveryOrderAndRoundRobinDoesNot() throws Exception {
        camel.addRoutes(new RouteBuilder() {
            @Override public void configure() {
                from("direct:down").throwException(new IllegalStateException("down"));
                from("direct:a").setBody(constant("A"));
                from("direct:b").setBody(constant("B"));
                from("direct:turns").loadBalance().roundRobin().to("direct:down").to("direct:b").end();
                from("direct:backup").loadBalance().failover().to("direct:down").to("direct:b").end();
                from("direct:both").loadBalance().failover(1, false, true).to("direct:a").to("direct:b").end();
                from("direct:bothDown").loadBalance().failover(1, false, true).to("direct:down").to("direct:b").end();
                from("direct:allDown").loadBalance().failover().to("direct:down").to("direct:down").end();
            }
        });
        for (int i = 0; i < 2; i++) {
            assertThrows(Exception.class, () -> send("direct:turns"));
            assertEquals("B", send("direct:turns"));
            assertEquals("B", send("direct:backup"));
            assertEquals("A", send("direct:both"));
            assertEquals("B", send("direct:both"));
            assertEquals("B", send("direct:bothDown"));
            assertThrows(Exception.class, () -> send("direct:allDown"));
        }
    }

    private String send(String to) { return template.requestBody(to, "order", String.class); }
}
