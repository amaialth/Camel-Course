package com.course.camel;

import com.jayway.jsonpath.JsonPath;
import org.springframework.stereotype.Component;

@Component
public class Departments {

    public String pick(String order) {
        int total = JsonPath.read(order, "$.total");
        return total > 1000
            ? "file:data/shipping,file:data/manager"
            : "file:data/shipping";
    }
}
