package org.example.U1;

import org.example.ApplicationUtilities;

import java.util.Random;
import java.util.Scanner;

public class U1Ex1 {


    public static void main(String[] args) {
        System.out.println("Give me 2 numbers to count.");
        var scanner = new Scanner(System.in);
        int start = ApplicationUtilities.getIntInput(scanner, "start");
        int end = ApplicationUtilities.getIntInput(scanner, "end");
        System.out.println("Chose options: 1 class, 2 anonym class, 3 lambda");
        int choice = ApplicationUtilities.getIntInput(scanner, "choice");
        switch (choice) {
            case 1 -> RunNewClassRunnable(start, end);
            case 2 -> RunNewClassAnon(start, end);
            case 3 -> RunNewClassLambda(start, end);
        }


    }

    private static void RunNewClassAnon(int start, int end) {
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                function(start, end);
            }
        });
        thread.start();
    }

    private static void RunNewClassLambda(int start, int end) {
        Thread thread = new Thread(() -> {
            function(start, end);
        });
        thread.start();
    }

    private static void function(int start, int end) {
        var random = new Random();
        System.out.print("Thread started.");
        System.out.println("Thread counting from: " + start + " to: " + end);
        if (start > end) {
            for (int i = start; i >= end; i--) {
                System.out.print(i + ", ");
                try {
                    Thread.sleep(random.nextInt(1, 1001));
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        } else {
            for (int i = start; i <= end; i++) {
                System.out.print(i + ", ");
                try {
                    Thread.sleep(random.nextInt(1, 1001));
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }


    private static void RunNewClassRunnable(int start, int end) {
        var runnableClass = new U1Ex2Runnable(start, end);
        Thread thread = new Thread(runnableClass);
        thread.start();
    }

    private record U1Ex2Runnable(int number1, int number2) implements Runnable {

        @Override
            public void run() {
                function(number1, number2);
            }
        }
}
