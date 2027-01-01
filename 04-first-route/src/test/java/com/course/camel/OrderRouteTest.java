package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "camel.main.run-controller=false")
class OrderRouteTest {

    @Test
    void goodOrderGetsATotal() throws Exception {
        String id = "test-" + System.nanoTime();
        drop(id + ".csv", "laptop,2,900\nmouse,3,20\n");
        Path total = Path.of("data/totals", id + ".txt");
        await(total);
        assertEquals("Total: 1860", Files.readString(total));
        Files.delete(total);
        await(Path.of("data/orders/.camel", id + ".csv"));
        Files.delete(Path.of("data/orders/.camel", id + ".csv"));
    }

    @Test
    void badOrderGoesToTheErrorFolder() throws Exception {
        String id = "bad-" + System.nanoTime();
        drop(id + ".csv", "laptop,two,900\n");
        Path error = Path.of("data/orders/.error", id + ".csv");
        await(error);
        assertFalse(Files.exists(Path.of("data/totals", id + ".txt")));
        Files.delete(error);
    }

    private static void drop(String name, String text) throws Exception {
        Files.createDirectories(Path.of("data/orders"));
        Path tmp = Files.writeString(Path.of("data", name), text);
        Files.move(tmp, Path.of("data/orders", name));
    }

    private static void await(Path p) throws Exception {
        for (int i = 0; i < 100 && !Files.exists(p); i++) Thread.sleep(100);
    }
}
