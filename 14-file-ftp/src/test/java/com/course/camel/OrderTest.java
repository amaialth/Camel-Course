package com.course.camel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

@ExtendWith(OutputCaptureExtension.class)
@SpringBootTest(properties = "camel.main.run-controller=false")
class OrderTest {

    @Test
    void waitsUntilTheSlowFileIsFinished(CapturedOutput log) throws Exception {
        Path in = Files.createDirectories(Path.of("data/orders")).resolve("order-1001.csv");
        List<String> lines = List.of("lamp,40", "desk,200", "chair,90", "mouse,25", "cable,5");
        try (PrintWriter file = new PrintWriter(Files.newBufferedWriter(in), true)) {
            for (String line : lines) { file.println(line); Thread.sleep(600); }
        }
        for (int i = 0; i < 100 && !log.getOut().contains("sent to the partner"); i++) Thread.sleep(100);
        assertTrue(log.getOut().contains("order-1001.csv: total 360"));
        assertEquals(lines, Files.readAllLines(Path.of("data/partner/order-1001.csv")));
        for (int i = 0; i < 50 && !Files.exists(Path.of("data/archive/order-1001.csv")); i++) Thread.sleep(100);
        assertEquals(lines, Files.readAllLines(Path.of("data/archive/order-1001.csv")));
    }
}
