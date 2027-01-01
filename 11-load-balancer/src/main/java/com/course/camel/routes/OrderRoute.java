package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class OrderRoute extends RouteBuilder {

    @Override
    public void configure() {
        from("file:data/orders?includeExt=json&moveFailed=.error")
            .routeId("orders")
            .convertBodyTo(String.class)
            .loadBalance().failover(1, false, true)
                .to("http://localhost:9090/warehouse-a")
                .to("http://localhost:8080/warehouse-b")
            .end()
            .log("${header.CamelFileName}: ${body}");
    }
}
