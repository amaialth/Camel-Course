# 04. Your first route

Pick up a CSV order, add up the total in a processor, and write the result to a file.

- `routes/OrderRoute.java`: the route
- `routes/OrderTotal.java`: the processor

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

In another terminal, send the orders:

```bash
printf 'laptop,2,900\nmouse,3,20\n' > data/orders/order-1001.csv
echo 'laptop,two,900' > data/orders/order-1002.csv
```

`data/totals/order-1001.txt` holds `Total: 1860`. The second order is broken: Camel logs the error and moves the file to `data/orders/.error`.

Run the test with `./mvnw test`.
