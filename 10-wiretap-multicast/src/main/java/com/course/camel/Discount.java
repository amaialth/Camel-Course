package com.course.camel;

import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class Discount {

    public void apply(Map<String, Object> order) {
        int total = (int) order.get("total");
        order.put("total", total - 50);
    }
}
