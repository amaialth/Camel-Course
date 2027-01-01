package com.course.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class TeamRoutes extends RouteBuilder {

    @Override
    public void configure() {
        from("direct:audit").routeId("audit")
            .delay(1000)
            .log("${header.CamelFileName}: came in with ${body[total]}");

        from("direct:billing").routeId("billing").log("got the order");
        from("direct:stock").routeId("stock").log("got the order");
        from("direct:wrap").routeId("wrap").log("step: wrap");
        from("direct:ship").routeId("ship").log("step: ship");
    }
}
