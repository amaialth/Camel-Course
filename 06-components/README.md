# 06. Components

One route with three components: a timer, HTTP and a file.

- `routes/PriceRoute.java`: the route
- `routes/ShopApi.java`: plays the web API

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

Every five seconds, a new file with prices appears in `data/prices`.

Run the test with `./mvnw test`.
