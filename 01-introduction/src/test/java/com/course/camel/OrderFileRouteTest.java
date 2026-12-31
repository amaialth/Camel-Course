package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "camel.main.run-controller=false")
class OrderFileRouteTest {

    @Test
    void movesTheFileAndKeepsTheOriginalInDotCamel() throws Exception {
        String name = "test-" + System.nanoTime() + ".txt";
        Files.writeString(Path.of("data/input").resolve(name), "order 1001");
        Path out = Path.of("data/output", name);
        Path done = Path.of("data/input/.camel", name);
        for (int i = 0; i < 100 && !(Files.exists(out) && Files.exists(done)); i++) Thread.sleep(100);
        assertEquals("order 1001", Files.readString(out));
        assertTrue(Files.exists(done));
        Files.delete(out);
        Files.delete(done);
    }
}
