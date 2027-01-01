# 02. Architecture

One route that reads a file, changes the text to upper case and writes the result. `ContextReport.java` prints what is inside the running Camel context.

- `routes/UppercaseRoute.java`: the route
- `routes/UppercaseProcessor.java`: the processor
- `ContextReport.java`: lists the routes, endpoints and components

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

In another terminal, send an order:

```bash
echo "order 1001, 2 laptops" > data/input/order-1001.txt
```

The file appears in `data/output` in upper case.

Run the test with `./mvnw test`.
