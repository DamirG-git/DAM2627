package org.example.U1;

import org.example.ApplicationUtilities;

import java.util.Iterator;
import java.util.Scanner;

public class U1Ex3 extends U1Ex2 {


    public static void main(String[] args) {
        System.out.println("Give me number of threads to launch.");
        var scanner = new Scanner(System.in);
        int threads = ApplicationUtilities.getIntInput(scanner, "threads");
        Thread thread = new Thread(new U1Ex3Runnable(threads));
        thread.start();
    }

    private static class U1Ex3Runnable extends U1Ex2Runnable {
        public U1Ex3Runnable(int threads) {
            super(threads);
        }

        @Override
        public void run() {
            super.createThreads();
            listThreadState();
        }

        public void listThreadState() {
            //Ex 3 modification.

            while (!threadsList.isEmpty()) {
                Iterator<Thread> iterator = threadsList.iterator();
                while (iterator.hasNext()) {
                    var thread = iterator.next();
                    var name = thread.getName();
                    System.out.println("Thread [" + name + "]" + " is currently " + thread.getState());
                    if (thread.getState() == Thread.State.TERMINATED) {
                        System.out.println("Thread [" + name + "]" + " finished, being removed");
                        iterator.remove();
                    }
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }


            }
        }


    }
}
