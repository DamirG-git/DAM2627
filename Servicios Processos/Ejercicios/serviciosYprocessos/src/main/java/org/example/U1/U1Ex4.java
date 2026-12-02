package org.example.U1;

import java.util.Random;
import java.util.Scanner;

public class U1Ex4 {


    public static volatile boolean running = true;


    public static void main(String[] args) {

        var scanner = new Scanner(System.in);
        System.out.println("Press enter to stop the count");
        var thread = new Thread(new U1Ex4Runnable());
        thread.start();
        var input =  scanner.nextLine().trim();
        if (input.isEmpty()) {
            running = false;
        }

    }


    private static class U1Ex4Runnable implements Runnable {
        Random random = new Random();

        @Override
        public void run() {
            var value = random.nextInt(10, 21);
            var end = value + 1;
            System.out.println("Press enter to stop the count when it reaches: " + value);
            var count = 0;
            while (running) {
                count++;
                if (count <= 5) System.out.println(count);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                if(count==end) {
                    System.out.println("Timer finished counting at: " + count + "/" + value);
                    return;
                }
            }
            if (value == count) {
                System.out.println("Timer was correctly stopped at: " + count + "/" + value);
            } else {
                System.out.println("Timer was incorrectly stopped at: " + count + "/" + value);
                System.out.println("Try again.");
            }


        }
    }
}

