package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.camel.CamelContext;
import org.apache.camel.ProducerTemplate;
import org.apache.camel.builder.AdviceWith;
import org.apache.camel.builder.RouteBuilder;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "camel.main.run-controller=false")
class OrderTest {
    @Autowired CamelContext camel;
    @Autowired ProducerTemplate template;
    final List<String> seen = new CopyOnWriteArrayList<>();

    @Test
    void theAuditKeepsTheFirstTotalAndTheSlipPicksTheSteps() throws Exception {
        AdviceWith.adviceWith(camel, "orders", r -> r.replaceFromWith("direct:in"));
        for (String id : new String[] {"audit", "wrap", "ship"}) AdviceWith.adviceWith(camel, id, r -> r.weaveAddLast().process(e -> note(id, e.getMessage().getBody(Map.class))));
        template.sendBody("direct:in", "{\"id\": 1001, \"total\": 250, \"gift\": true}");
        assertEquals(List.of("wrap 200", "ship 200"), seen);   // the tap has not finished: nobody waited for it
        template.sendBody("direct:in", "{\"id\": 1002, \"total\": 80, \"gift\": false}");
        for (int i = 0; i < 50 && seen.size() < 5; i++) Thread.sleep(100);
        assertEquals(List.of("audit 250", "audit 80", "ship 200", "ship 30", "wrap 200"), seen.stream().sorted().toList());
    }

    @Test
    void multicastSharesTheObjectToo() throws Exception {
        camel.addRoutes(new RouteBuilder() {
            @Override public void configure() {
                from("direct:m").multicast().to("direct:change", "direct:look").end();
                from("direct:change").bean(Discount.class);
                from("direct:look").process(e -> note("look", e.getMessage().getBody(Map.class)));
            }
        });
        template.sendBody("direct:m", new java.util.HashMap<>(Map.of("total", 250)));
        assertEquals(List.of("look 200"), seen);
    }

    private void note(String who, Map<?, ?> order) { seen.add(who + " " + order.get("total")); }
}
