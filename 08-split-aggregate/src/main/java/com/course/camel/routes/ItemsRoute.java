package com.course.camel.routes;

import com.course.camel.AddPrices;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class ItemsRoute extends RouteBuilder {

    @Override
    public void configure() {
        from("file:data/orders?includeExt=csv&moveFailed=.error")
            .routeId("items")
            .split(body().tokenize("\n"), new AddPrices())
                .log("${header.CamelFileName}: ${body}")
            .end()
            .log("${header.CamelFileName}: TOTAL ${body}")
            .to("file:data/totals");
    }
}
