package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class UppercaseRoute extends RouteBuilder {

    private final UppercaseProcessor uppercase;

    public UppercaseRoute(UppercaseProcessor uppercase) {
        this.uppercase = uppercase;
    }

    @Override
    public void configure() {
        from("file:data/input")
            .routeId("uppercase-route")
            .process(uppercase)
            .to("file:data/output")
            .log("Done: ${header.CamelFileName}");
    }
}
