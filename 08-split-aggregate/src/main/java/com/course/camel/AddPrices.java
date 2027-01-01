package com.course.camel;

import org.apache.camel.AggregationStrategy;
import org.apache.camel.Exchange;

public class AddPrices implements AggregationStrategy {

    @Override
    public Exchange aggregate(Exchange total, Exchange item) {
        String line = item.getMessage().getBody(String.class);
        int price = Integer.parseInt(line.split(",")[1].trim());
        int before = total == null ? 0 : total.getMessage().getBody(Integer.class);
        item.getMessage().setBody(String.valueOf(before + price));
        return item;
    }
}
