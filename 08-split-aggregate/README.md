# 08. Splitter and aggregator

Split an order into its items, then add the prices up again. The splitter has its own aggregation strategy, so two orders never mix.

- `routes/ItemsRoute.java`: the route
- `AddPrices.java`: adds the prices

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

In another terminal, send the orders:

```bash
printf 'lamp,40\ndesk,200\nchair,90\nmouse,25\ncable,5\n' > data/orders/order-1001.csv
printf 'lamp,40\nchair,90\npen,2\n' > data/orders/order-1002.csv
```

The log shows a total of 360 for the first order and 132 for the second.

Run the test with `./mvnw test`.
