package com.course.camel.routes;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Opens the exchange and prints what is inside. */
public class Inspect implements Processor {

    private static final Logger log = LoggerFactory.getLogger(Inspect.class);

    @Override
    public void process(Exchange exchange) {
        var message = exchange.getMessage();
        log.info("Exchange: {}", exchange.getExchangeId());
        log.info("Body is a {}", message.getBody().getClass().getSimpleName());
        log.info("As text: {}", message.getBody(String.class).strip());
        log.info("File name: {}", message.getHeader("CamelFileName"));
    }
}
