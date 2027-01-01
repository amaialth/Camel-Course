package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.util.FileSystemUtils;

@ExtendWith(OutputCaptureExtension.class)
@SpringBootTest(properties = "camel.main.run-controller=false")
class OrderTest {

    @BeforeEach @AfterEach
    void clean() throws Exception { FileSystemUtils.deleteRecursively(Path.of("data")); }

    @Test
    void retryHelpsTheChairAndTheDeskGoesToTheFailedFolder(CapturedOutput log) throws Exception {
        order(1001, "\"item\": \"lamp\""); order(1002, "\"item\": \"chair\""); order(1003, "\"item\": \"desk\"");
        waitFor(log, "order-1001.json: packed");
        waitFor(log, "order-1002.json: packed");
        waitFor(log, "order-1003.json: There is no item called desk");
        for (int i = 0; i < 50 && !Files.exists(Path.of("data/failed/order-1003.json")); i++) Thread.sleep(100);
        assertTrue(Files.readString(Path.of("data/failed/order-1003.json")).contains("desk"));
        assertTrue(!log.getOut().contains("Cannot store file"));
    }

    private void order(int id, String rest) throws Exception {
        Path ready = Files.writeString(Files.createDirectories(Path.of("data")).resolve("t"), "{\"id\": " + id + ", " + rest + "}");
        Files.move(ready, Files.createDirectories(Path.of("data/orders")).resolve("order-" + id + ".json"));
    }

    private void waitFor(CapturedOutput log, String text) throws Exception {
        for (int i = 0; i < 150 && !log.getOut().contains(text); i++) Thread.sleep(100);
        assertTrue(log.getOut().contains(text), text);
    }
}
