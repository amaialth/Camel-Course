package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "camel.main.run-controller=false")
class ItemsTest {

    @ParameterizedTest
    @CsvSource({"'lamp,40;desk,200;chair,90;mouse,25;cable,5',360", "'lamp,40;chair,90;pen,2',132", "'phone,600;case,20',620"})
    void eachOrderGetsItsOwnTotal(String items, String total) throws Exception {
        String name = "test-" + System.nanoTime() + ".csv";
        Files.createDirectories(Path.of("data/orders"));
        Path tmp = Files.writeString(Path.of("data", name), items.replace(";", "\n"));
        Files.move(tmp, Path.of("data/orders", name));
        Path target = Path.of("data/totals", name);
        Path done = Path.of("data/orders/.camel", name);
        for (int i = 0; i < 100 && !Files.exists(done); i++) Thread.sleep(100);
        assertEquals(total, Files.readString(target));
        Files.delete(target);
        Files.delete(done);
    }
}
