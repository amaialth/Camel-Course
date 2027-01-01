package com.course.camel.routes;

import com.course.camel.Total;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class OrderRoute extends RouteBuilder {

    @Override
    public void configure() {
        from("file:data/orders?includeExt=csv&move=../archive/${file:name}&readLock=changed")
            .routeId("orders")
            .convertBodyTo(String.class)
            .setVariable("total").method(Total.class)
            .log("${header.CamelFileName}: total ${variable.total}")
            .to("ftp:shop@localhost:2121?password={{partner.password}}"
                + "&passiveMode=true&tempPrefix=uploading-")
            .log("${header.CamelFileName}: sent to the partner");
    }
}
