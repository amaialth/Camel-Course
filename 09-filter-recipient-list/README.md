# 09. Filter and recipient list

Stop unpaid orders, and send each paid order to its own list of places.

- `routes/PaidRoute.java`: the route
- `Departments.java`: picks the places for an order

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

In another terminal, send the orders:

```bash
echo '{"id": 1001, "total": 250, "paid": true}' > data/orders/order-1001.json
echo '{"id": 1002, "total": 5000, "paid": true}' > data/orders/order-1002.json
echo '{"id": 1003, "total": 80, "paid": false}' > data/orders/order-1003.json
```

Order 1001 goes to `data/shipping`, and 1002 goes to `data/shipping` and `data/manager`. Order 1003 is not paid, so it goes nowhere.

Run the test with `./mvnw test`.
