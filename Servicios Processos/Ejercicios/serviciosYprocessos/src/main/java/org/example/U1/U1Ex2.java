package org.example.U1;

import org.example.ApplicationUtilities;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class U1Ex2 {

    public static void main(String[] args) {
        System.out.println("Give me number of threads to launch.");
        var scanner = new Scanner(System.in);
        int threads = ApplicationUtilities.getIntInput(scanner, "threads");
        Thread thread = new Thread(new U1Ex2Runnable(threads));
        thread.start();
    }

    protected static class U1Ex2Runnable implements Runnable {

        final int threads;
        final List<Thread> threadsList = new ArrayList<>();

        public U1Ex2Runnable(int threads) {
            this.threads = threads;
        }

        @Override
        public void run() {
            createThreads();
        }



        public void createThreads() {
            for (int i = 1; i <= threads; i++) {
                var threadNumber = i;
                var thread = new Thread(() -> {
                    var random = new Random();
                    var end = random.nextInt(1, 101);
                    var name = Thread.currentThread().getName();
                    System.out.println("Thread [" + threadNumber + "]" + " with name " + name + " ends on " + end);
                    for (var j = 1; j <= end; j++) {
                        if (ApplicationUtilities.isPrime(j)) {
                            System.out.println("Thread [" + name + "] " + "prime number: " + j);
                            try {
                                Thread.sleep(random.nextInt(500, 1001));
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }
                });
                threadsList.add(thread);
                thread.start();
            }
            System.out.println("All threads started.");
        }
    }
}
