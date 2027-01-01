package com.course.camel;

import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class Steps {

    public String plan(Map<String, Object> order) {
        return order.get("gift").equals(true)
            ? "direct:wrap,direct:ship"
            : "direct:ship";
    }
}
