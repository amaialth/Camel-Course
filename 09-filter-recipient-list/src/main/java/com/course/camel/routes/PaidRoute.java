package com.course.camel.routes;

import com.course.camel.Departments;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class PaidRoute extends RouteBuilder {

    @Override
    public void configure() {
        from("file:data/orders?includeExt=json&moveFailed=.error")
            .routeId("paid")
            .filter().jsonpath("$[?(@.paid == true)]")
                .log("${header.CamelFileName}: paid")
                .setHeader("places", method(Departments.class))
                .recipientList(header("places"))
                .log("${header.CamelFileName}: sent to ${header.places}")
            .end();
    }
}
