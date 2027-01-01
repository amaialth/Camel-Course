package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

/** Plays the web API. In real life, this is somebody else's system. */
@Component
public class ShopApi extends RouteBuilder {

    @Override
    public void configure() {
        from("platform-http:/prices")
            .routeId("shop-api")
            .setHeader("Content-Type", constant("application/json"))
            .setBody(constant("{\"laptop\": 900, \"mouse\": 20}"));
    }
}
