# 01. Introduction to Apache Camel

The same job twice: watch `data/input` and move every new file to `data/output`.

- `plain/PlainJavaFileMover.java`: plain Java, 43 lines
- `routes/OrderFileRoute.java`: an Apache Camel route, three lines

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

In another terminal, drop in an order:

```bash
echo "order 1001, 2 laptops" > data/input/order-1001.txt
```

The file appears in `data/output`, and Camel moves the original to `data/input/.camel`.

Run the test with `./mvnw test`.
