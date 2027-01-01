package com.course.camel.routes;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

/** Each line is item,quantity,price. The body becomes the order total. */
@Component
public class OrderTotal implements Processor {

    @Override
    public void process(Exchange exchange) {
        String csv = exchange.getMessage().getBody(String.class);
        int total = 0;
        for (String line : csv.strip().split("\\R")) {
            String[] cell = line.split(",");
            total += Integer.parseInt(cell[1]) * Integer.parseInt(cell[2]);
        }
        exchange.getMessage().setBody("Total: " + total);
    }
}
