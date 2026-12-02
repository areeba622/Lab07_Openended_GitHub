package scdLab;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ThreadLogger {

    public static synchronized void log(String message) {

        try (FileWriter writer =
                new FileWriter("logs/thread-log.txt", true)) {

            writer.write(
                LocalDateTime.now()
                + " | "
                + Thread.currentThread().getName()
                + " | "
                + message
                + System.lineSeparator()
            );

        } catch (IOException e) {

            System.out.println("Logging error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {

            ThreadLogger.log("Thread started");
            ThreadLogger.log("Performing calculations");
            ThreadLogger.log("Thread finished");

        }, "Worker-1");

        Thread t2 = new Thread(() -> {

            ThreadLogger.log("Thread started");
            ThreadLogger.log("Logging information");
            ThreadLogger.log("Thread finished");

        }, "Worker-2");

        t1.start();
        t2.start();

        try {

            t1.join();
            t2.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }

        System.out.println("Logging completed.");
    }
}
