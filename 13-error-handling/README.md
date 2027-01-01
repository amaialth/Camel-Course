# 13. Error handling

Try a failed order again, move it to a dead letter folder, and log the reason. An error that can never go away gets no second try.

- `routes/OrderRoute.java`: the route and its error rules
- `Stock.java`: plays a stock service that is sometimes busy

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

In another terminal, send the orders:

```bash
echo '{"id": 1001, "item": "lamp"}' > data/orders/order-1001.json
echo '{"id": 1002, "item": "chair"}' > data/orders/order-1002.json
echo '{"id": 1003, "item": "desk"}' > data/orders/order-1003.json
```

The lamp works at once. The chair works after two retries. The desk goes to `data/failed`, and the log says why.

Run the test with `./mvnw test`.
