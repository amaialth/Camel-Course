# 15. HTTP and REST

Give a route its own web address, and call another service with HTTP.

- `routes/ProductRoute.java`: the REST address and the HTTP call
- `PriceService.java`: plays the other service, on port 9090

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

In another terminal, ask for two products:

```bash
curl -i http://localhost:8080/products/lamp
curl -i http://localhost:8080/products/sofa
```

The lamp gives `{"price": 40}`. The sofa gives a 404. To see the mistake from the video, remove `bridgeEndpoint=true`.

Run the test with `./mvnw test`.
