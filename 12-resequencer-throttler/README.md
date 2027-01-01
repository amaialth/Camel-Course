# 12. Resequencer and throttler

Sort orders by time, and ship one every second.

- `routes/OrderRoute.java`: the route

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

In another terminal, send the orders:

```bash
echo '{"id": 1001, "placed": "10:07"}' > data/orders/order-1001.json
echo '{"id": 1002, "placed": "10:05"}' > data/orders/order-1002.json
echo '{"id": 1003, "placed": "10:06"}' > data/orders/order-1003.json
echo '{"id": 1004, "placed": "10:05"}' > data/orders/order-1004.json
```

After about five seconds, the orders ship as 1002, 1004, 1003, 1001. To see the mistake from the video, remove `.allowDuplicates()`: one order with the time 10:05 disappears.

Run the test with `./mvnw test`.
