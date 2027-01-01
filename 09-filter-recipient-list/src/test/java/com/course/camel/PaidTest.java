package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "camel.main.run-controller=false")
class PaidTest {

    @ParameterizedTest
    @CsvSource({"250,true,true,false", "5000,true,true,true", "80,false,false,false"})
    void onlyPaidOrdersLeave(int total, boolean paid, boolean shipping, boolean manager) throws Exception {
        String name = "test-" + System.nanoTime() + ".json";
        Files.createDirectories(Path.of("data/orders"));
        Path tmp = Files.writeString(Path.of("data", name), "{\"total\": " + total + ", \"paid\": " + paid + "}");
        Files.move(tmp, Path.of("data/orders", name));
        Path done = Path.of("data/orders/.camel", name);
        for (int i = 0; i < 100 && !Files.exists(done); i++) Thread.sleep(100);
        assertEquals(shipping, Files.deleteIfExists(Path.of("data/shipping", name)));
        assertEquals(manager, Files.deleteIfExists(Path.of("data/manager", name)));
        Files.delete(done);
    }
}
