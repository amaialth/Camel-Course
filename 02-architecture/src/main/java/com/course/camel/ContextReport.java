package com.course.camel;

import org.apache.camel.CamelContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/** Asks the running CamelContext what it is holding. */
@Component
public class ContextReport {

    private static final Logger log = LoggerFactory.getLogger(ContextReport.class);
    private final CamelContext context;

    public ContextReport(CamelContext context) {
        this.context = context;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void print() {
        log.info("Context:    {} is {}", context.getName(), context.getStatus());
        context.getRoutes().forEach(r -> log.info("Route:      {}", r.getRouteId()));
        context.getEndpoints().forEach(e -> log.info("Endpoint:   {}", e.getEndpointUri()));
        context.getComponentNames().forEach(c -> log.info("Component:  {}", c));
    }
}
