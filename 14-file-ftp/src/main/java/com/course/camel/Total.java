package com.course.camel;

public class Total {

    public int add(String order) {
        return order.lines()
            .mapToInt(line -> Integer.parseInt(line.split(",")[1]))
            .sum();
    }
}
