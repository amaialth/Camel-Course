package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class ProductRoute extends RouteBuilder {

    @Override
    public void configure() {
        rest("/products")
            .get("/{name}").to("direct:product");

        from("direct:product")
            .routeId("products")
            .log("asked for ${header.name}")
            .toD("http://localhost:9090/prices/${header.name}"
                + "?bridgeEndpoint=true&throwExceptionOnFailure=false")
            .log("answer: ${body}");
    }
}
