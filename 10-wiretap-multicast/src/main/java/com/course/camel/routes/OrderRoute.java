package com.course.camel.routes;

import com.course.camel.CopyOrder;
import com.course.camel.Discount;
import com.course.camel.Steps;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class OrderRoute extends RouteBuilder {

    @Override
    public void configure() {
        from("file:data/orders?includeExt=json&moveFailed=.error")
            .routeId("orders")
            .unmarshal().json()
            .wireTap("direct:audit").onPrepare(new CopyOrder())
            .bean(Discount.class)
            .log("${header.CamelFileName}: to pay ${body[total]}")
            .multicast()
                .to("direct:billing", "direct:stock")
            .end()
            .routingSlip(method(Steps.class));
    }
}
