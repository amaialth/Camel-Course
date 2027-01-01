# 11. Load balancer

Share orders between two warehouses. Warehouse A is down, so failover sends each order to B.

- `routes/OrderRoute.java`: the load balancer
- `routes/WarehouseRoute.java`: warehouse B

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

In another terminal, send the orders:

```bash
echo '{"id": 1001, "total": 100}' > data/orders/order-1001.json
echo '{"id": 1002, "total": 200}' > data/orders/order-1002.json
echo '{"id": 1003, "total": 300}' > data/orders/order-1003.json
echo '{"id": 1004, "total": 400}' > data/orders/order-1004.json
```

All four orders are `packed by B`. To see the mistake from the video, use `roundRobin()` in place of `failover(1, false, true)`.

Run the test with `./mvnw test`.
