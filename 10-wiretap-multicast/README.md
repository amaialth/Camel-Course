# 10. Wire tap, multicast and routing slip

Send a copy to the audit, tell two teams, and give each order its own steps.

- `routes/OrderRoute.java`: the main route
- `routes/TeamRoutes.java`: the teams
- `CopyOrder.java`: makes a real copy for the audit
- `Steps.java`: picks the steps for an order

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

In another terminal, send the orders:

```bash
echo '{"id": 1001, "total": 250, "gift": true}' > data/orders/order-1001.json
echo '{"id": 1002, "total": 80, "gift": false}' > data/orders/order-1002.json
```

The audit logs 250, and the customer pays 200. To see the mistake from the video, remove `.onPrepare(new CopyOrder())`.

Run the test with `./mvnw test`.
