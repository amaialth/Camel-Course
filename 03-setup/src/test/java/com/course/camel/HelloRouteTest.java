package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.camel.CamelContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "camel.main.run-controller=false")
class HelloRouteTest {

    @Autowired CamelContext context;

    @Test
    void helloRouteIsRunning() {
        assertTrue(context.getRouteController().getRouteStatus("hello-route").isStarted());
    }
}
