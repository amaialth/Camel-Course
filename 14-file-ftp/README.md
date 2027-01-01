# 14. Files and FTP

Read a folder, move each file to an archive, and send it to a partner with FTP. Camel waits until a file is complete.

- `routes/OrderRoute.java`: the route, with `readLock=changed` and `tempPrefix`
- `PartnerServer.java`: a small FTP server on port 2121, only for this demo
- `Total.java`: adds the prices

Versions: Apache Camel 4.22.3 LTS, Spring Boot 4.1.4, Java 21.

## Run it

```bash
./mvnw spring-boot:run
```

In another terminal, send an order:

```bash
for line in lamp,40 desk,200 chair,90 mouse,25 cable,5; do echo $line; sleep 0.5; done > data/orders/order-1001.csv
```

This writes the order slowly, one line at a time. The log shows a total of 360, and `data/archive` and `data/partner` both hold all five lines. To see the mistake from the video, remove `&readLock=changed`.

The password `demo` is only for the small test server. Use SFTP for real files that go over the internet.

Run the test with `./mvnw test`.
