package com.course.camel;

import java.util.HashMap;
import java.util.Map;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;

public class CopyOrder implements Processor {

    @Override
    public void process(Exchange exchange) {
        Map<?, ?> order = exchange.getMessage().getBody(Map.class);
        exchange.getMessage().setBody(new HashMap<>(order));
    }
}
