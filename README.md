# Apache Camel and Spring Boot Course

Code for my video course on YouTube: [CreativeStudio14](https://www.youtube.com/@creativestudio-14).

Each module is a small project that runs by itself. Most modules show a mistake that is easy to make, explain why it happens, and fix it.

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run a module

You need Java 21 or newer. Maven comes with each project.

```bash
git clone https://github.com/amaialth/Camel-Course.git
cd Camel-Course/01-introduction
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd` in place of `./mvnw`. The README in each folder shows what to send and what you should see. Run the tests with `./mvnw test`.

## Foundations

| Module | Code | What you learn |
|---|---|---|
| 01 | [Introduction](01-introduction) | What Camel is, and the same file job in plain Java and in a Camel route |
| 02 | [Architecture](02-architecture) | The Camel context, routes, endpoints, components and processors |
| 03 | [Project setup](03-setup) | start.spring.io, versions, the Camel BOM, and why the app stops |
| 04 | [Your first route](04-first-route) | Pick up an order, add up the total, write a file |
| 05 | [Exchange and message](05-exchange) | The exchange, headers, properties and variables |
| 06 | [Components](06-components) | A timer, HTTP and a file in one route |

## Integration patterns

| Module | Code | What you learn |
|---|---|---|
| 07 | [Content-based router](07-content-router) | `choice()`, `when()` and `otherwise()` with JSONPath |
| 08 | [Splitter and aggregator](08-split-aggregate) | Split an order, add it up, and keep two orders apart |
| 09 | [Filter and recipient list](09-filter-recipient-list) | Stop unpaid orders, and pick the places for each order |
| 10 | [Wire tap and multicast](10-wiretap-multicast) | Wire tap, multicast and a routing slip |
| 11 | [Load balancer](11-load-balancer) | Round robin and failover between two servers |
| 12 | [Resequencer and throttler](12-resequencer-throttler) | Sort orders, and ship one every second |
| 13 | [Error handling](13-error-handling) | Retries, the dead letter channel and `onException()` |

## Connecting systems

| Module | Code | What you learn |
|---|---|---|
| 14 | [Files and FTP](14-file-ftp) | Read a folder, and send files with FTP |
| 15 | [HTTP and REST](15-http-rest) | The REST DSL, and calls to another service |

## Planned modules

- 16: JMS and ActiveMQ
- 17: Kafka
- 18: Databases
- 19: Timer and Quartz
- 20: AWS and Google Cloud
- 21: Beans and processors
- 22: Route templates
- 23: Error handling in depth
- 24: Transactions
- 25: Parallel processing
- 26: Route control
- 27: Type converters
- 28: Monitoring
- 29: Docker and Kubernetes
- 30: Unit testing
- 31: Integration testing

## Older examples

`camel-starter-project` and `05-exchange-header-message` come from an earlier version of this course. For module 5, use [05-exchange](05-exchange).

## Instructor

Anbumani Mailathipathy, Lead Software Engineer, Java and microservices
