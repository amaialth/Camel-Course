package com.course.camel;

import java.util.Map;

public class Stock {

    private int calls;

    public void check(Map<String, Object> order) {
        if (order.get("item").equals("chair") && ++calls < 3) {
            throw new IllegalStateException("The stock service is busy");
        }
        if (order.get("item").equals("desk")) {
            throw new IllegalArgumentException("There is no item called desk");
        }
    }
}
