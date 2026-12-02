package org.example.U1;

import org.example.ApplicationUtilities;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.file.Path;
import java.util.Scanner;

public class U1Ex5 {

    static final Path path = Path.of(
            System.getProperty("user.dir"),
            "src", "main", "java", "org", "example", "U1", "files", "output.txt"
    );

    public static boolean running = true;


    public static void main(String[] args) {
        System.out.println("Tell me how frequently to write \" hello world! \"");
        var scanner = new Scanner(System.in);
        int frequency = ApplicationUtilities.getIntInput(scanner, "frequency");
        Thread thread = new Thread(() -> {

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(path.toFile(),false))) {
                while (true) {
                    try {
                        writer.write("hello world!");
                        writer.newLine();
                        writer.flush();
                        Thread.sleep(frequency* 1000L);
                    } catch (InterruptedException e) {
                        writer.flush();
                        break;
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        thread.start();
        while(running) {
            System.out.println("Write \"stop\" to finish.");
            var stop = scanner.nextLine().trim();
            if (stop.equals("stop")) {
                running = false;
                System.out.println("Stopping...");
                thread.interrupt();
                break;
            }
        }


    }

}
