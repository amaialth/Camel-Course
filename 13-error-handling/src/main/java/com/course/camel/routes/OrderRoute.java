package com.course.camel.routes;

import com.course.camel.Stock;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class OrderRoute extends RouteBuilder {

    @Override
    public void configure() {
        errorHandler(deadLetterChannel("direct:failed").useOriginalMessage()
            .maximumRedeliveries(3).redeliveryDelay(1000));
        onException(IllegalArgumentException.class)
            .maximumRedeliveries(0).useOriginalMessage();

        from("file:data/orders?includeExt=json")
            .routeId("orders")
            .unmarshal().json()
            .log("${header.CamelFileName}: checking the stock")
            .bean(Stock.class)
            .log("${header.CamelFileName}: packed");

        from("direct:failed")
            .routeId("failed")
            .log("${header.CamelFileName}: ${exception.message}")
            .to("file:data/failed");
    }
}
