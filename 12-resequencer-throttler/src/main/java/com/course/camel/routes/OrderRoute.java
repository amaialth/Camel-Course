package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class OrderRoute extends RouteBuilder {

    @Override
    public void configure() {
        from("file:data/orders?includeExt=json&sortBy=file:name")
            .routeId("orders")
            .unmarshal().json()
            .log("${header.CamelFileName}: placed at ${body[placed]}")
            .resequence(simple("${body[placed]}")).batch().allowDuplicates().timeout(5000)
            .throttle(1)
            .log("${header.CamelFileName}: shipped");
    }
}
