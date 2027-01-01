package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "camel.main.run-controller=false")
class RouterTest {

    @ParameterizedTest
    @CsvSource({"250,normal", "5000,big", "0,review"})
    void eachOrderGoesToItsFolder(int total, String folder) throws Exception {
        String name = "test-" + System.nanoTime() + ".json";
        Path tmp = Files.writeString(Path.of("data", name), "{\"total\": " + total + "}");
        Files.createDirectories(Path.of("data/orders"));
        Files.move(tmp, Path.of("data/orders", name));
        Path target = Path.of("data", folder, name);
        for (int i = 0; i < 100 && !Files.exists(target); i++) Thread.sleep(100);
        assertTrue(Files.exists(target));
        Files.delete(target);
        Path done = Path.of("data/orders/.camel", name);
        for (int i = 0; i < 50 && !Files.exists(done); i++) Thread.sleep(100);
        Files.deleteIfExists(done);
    }
}
