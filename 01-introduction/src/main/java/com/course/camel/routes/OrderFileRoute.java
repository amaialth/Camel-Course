package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class OrderFileRoute extends RouteBuilder {

    @Override
    public void configure() {
        from("file:data/input?readLock=changed")
            .log("Processing file: ${header.CamelFileName}")
            .to("file:data/output");
    }
}
