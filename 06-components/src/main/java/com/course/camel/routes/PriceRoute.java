package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class PriceRoute extends RouteBuilder {

    @Override
    public void configure() {
        from("timer:prices?period=5000")
            .routeId("price-route")
            .to("http://localhost:8080/prices")
            .log("Got ${body}")
            .to("file:data/prices?fileName=prices-${date:now:HHmmss}.json")
            .log("Saved ${header.CamelFileNameProduced}");
    }
}
