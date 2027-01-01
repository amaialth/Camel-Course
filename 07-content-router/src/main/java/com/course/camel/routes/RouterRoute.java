package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class RouterRoute extends RouteBuilder {

    @Override
    public void configure() {
        from("file:data/orders?includeExt=json&moveFailed=.error")
            .routeId("router")
            .choice()
                .when().jsonpath("$[?(@.total > 1000)]")
                    .log("${header.CamelFileName}: big")
                    .to("file:data/big")
                .when().jsonpath("$[?(@.total > 100)]")
                    .log("${header.CamelFileName}: normal")
                    .to("file:data/normal")
                .otherwise()
                    .log("${header.CamelFileName}: review")
                    .to("file:data/review")
            .end()
            .log("${header.CamelFileName}: done");
    }
}
