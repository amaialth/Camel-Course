package com.course.camel.plain;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/** The same job without Camel. Run main() to try it. */
public class PlainJavaFileMover {

    public static void main(String[] args) throws Exception {
        Path input = Files.createDirectories(Path.of("data/input"));
        Path output = Files.createDirectories(Path.of("data/output"));
        Path done = Files.createDirectories(input.resolve(".done"));

        while (true) {
            try (DirectoryStream<Path> files = Files.newDirectoryStream(input, Files::isRegularFile)) {
                for (Path file : files) {
                    moveOne(file, output, done);
                }
            }
            Thread.sleep(500);
        }
    }

    static void moveOne(Path file, Path output, Path done) {
        try {
            long size = Files.size(file);
            Thread.sleep(200);
            if (size != Files.size(file)) {
                return; // still being written, try again later
            }
            System.out.println("Processing file: " + file.getFileName());
            Files.copy(file, output.resolve(file.getFileName()), StandardCopyOption.REPLACE_EXISTING);
            Files.move(file, done.resolve(file.getFileName()), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.err.println("Failed, will retry: " + file + " " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
