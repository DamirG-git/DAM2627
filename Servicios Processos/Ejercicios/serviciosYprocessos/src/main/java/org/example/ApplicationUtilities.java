package org.example;

import java.util.Scanner;

public class ApplicationUtilities {

    public static int getIntInput(Scanner scanner, String label) {
        while (true) {
            System.out.println("Enter " + label + " number:");
            var raw = scanner.nextLine().trim();
            try {
                if (raw.isEmpty()) {
                    System.out.println(label + " is empty");
                    continue;
                }
                return Integer.parseInt(raw);
            } catch (NumberFormatException e) {
                System.out.println(label + " is invalid number: " + raw);
            }
        }

    }

    public static boolean isPrime(int n) {

        if (n < 2) return false;

        for (int i = 2; i < n; i++) {
            if (n % i == 0) return false;
        }

        return true;
    }
}
