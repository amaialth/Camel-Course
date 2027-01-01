package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

/** Plays the other system. It answers, and logs what arrived. */
@Component
public class WarehouseRoute extends RouteBuilder {

    @Override
    public void configure() {
        from("platform-http:/warehouse")
            .routeId("warehouse")
            .log("Arrived: customer=${header.customer} priority=${exchangeProperty.priority} total=${variable.total}")
            .removeHeaders("*")
            .setBody(constant("Packed"));
    }
}
