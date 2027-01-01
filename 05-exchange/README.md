# 05. Exchange, headers, properties and variables

Set a header, a property and a variable, then send the message to another system. Only the header arrives.

- `routes/Inspect.java`: prints what is inside the exchange
- `routes/SenderRoute.java`: sends the message
- `routes/WarehouseRoute.java`: plays the other system

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

In another terminal, send an order:

```bash
echo "order 1001, 2 laptops" > data/input/order-1001.txt
```

Compare the `Before`, `Arrived` and `After` lines in the log.

Run the test with `./mvnw test`.
