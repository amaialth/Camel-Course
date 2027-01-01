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
    void ordersLeaveInTheRightOrderAndNoneIsLost(CapturedOutput log) throws Exception {
        order(1001, "\"placed\": \"10:07\""); order(1002, "\"placed\": \"10:05\"");
        order(1003, "\"placed\": \"10:06\""); order(1004, "\"placed\": \"10:05\"");
        waitFor(log, "order-1001.json: shipped");
        int last = 0;
        for (int id : new int[] {1002, 1004, 1003, 1001}) {
            int at = log.getOut().indexOf("order-" + id + ".json: shipped");
            assertTrue(at > last, "order " + id);
            last = at;
        }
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
