package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class WarehouseRoute extends RouteBuilder {

    @Override
    public void configure() {
        from("platform-http:/warehouse-b")
            .routeId("warehouse-b")
            .setBody(constant("packed by B"));
    }
}
