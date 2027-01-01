package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class SenderRoute extends RouteBuilder {

    @Override
    public void configure() {
        from("file:data/input")
            .routeId("sender")
            .process(new Inspect())
            .setHeader("customer", constant("Asha"))
            .setProperty("priority", constant("high"))
            .setVariable("total", constant(1860))
            .log("Before: customer=${header.customer} priority=${exchangeProperty.priority} total=${variable.total}")
            .to("http://localhost:8080/warehouse")
            .log("After:  customer=${header.customer} priority=${exchangeProperty.priority} total=${variable.total}")
            .log("Body:   ${body}");
    }
}
