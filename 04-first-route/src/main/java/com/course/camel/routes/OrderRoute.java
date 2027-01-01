package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class OrderRoute extends RouteBuilder {

    private final OrderTotal orderTotal;

    public OrderRoute(OrderTotal orderTotal) {
        this.orderTotal = orderTotal;
    }

    @Override
    public void configure() {
        from("file:data/orders?includeExt=csv&moveFailed=.error")
            .routeId("order-route")
            .log("1. Picked up ${header.CamelFileName}")
            .process(orderTotal)
            .log("2. ${body}")
            .to("file:data/totals?fileName=${file:name.noext}.txt")
            .log("3. Wrote ${header.CamelFileNameProduced}");
    }
}
