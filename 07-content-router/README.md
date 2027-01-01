# 07. Content-based router

Send each order to a folder that fits its total. The first rule that matches wins, so the strict rule comes first.

- `routes/RouterRoute.java`: the route with `choice`, `when` and `otherwise`

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

In another terminal, send the orders:

```bash
echo '{"id": 1001, "total": 250}' > data/orders/order-1001.json
echo '{"id": 1002, "total": 5000}' > data/orders/order-1002.json
echo '{"id": 1003}' > data/orders/order-1003.json
```

The orders land in `data/normal`, `data/big` and `data/review`. To see the mistake from the video, put the `> 100` rule first.

Run the test with `./mvnw test`.
