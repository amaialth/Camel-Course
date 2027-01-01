# 03. Project setup

The smallest Camel and Spring Boot project: a timer that logs a line every three seconds.

- `pom.xml`: the Camel BOM and the starters
- `routes/HelloRoute.java`: the route
- `application.yml`: `run-controller: true` keeps the app running

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

The log shows `Hello from Apache Camel!` every three seconds.

Run the test with `./mvnw test`.
