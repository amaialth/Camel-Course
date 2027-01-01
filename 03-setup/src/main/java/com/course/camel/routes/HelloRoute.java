package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class HelloRoute extends RouteBuilder {

    @Override
    public void configure() {
        from("timer:hello?period=3000")
            .routeId("hello-route")
            .setBody(constant("Hello from Apache Camel!"))
            .log("${body}");
    }
}
