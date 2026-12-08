package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String registeredEmail = "ren@gmail.com";
        String registeredPassword = "ren1234";

        System.out.println("=== LOGIN ===");

        boolean isLoggedIn = false;
        int maxAttempts = 3;


        for (int attempt = 0; attempt <= maxAttempts; attempt++) {
            System.out.println("Enter email: ");
            String email = scanner.nextLine();
            System.out.println("Enter password: ");
            String password = scanner.nextLine();

            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                System.out.println("Login Successful. Welcome to CodeGo");
                isLoggedIn = true;
                break; // stop the loop, no more attempts needed
            } else {
                System.out.println("Invalid email or password");

                // show the attempts left only if there are any
                int remaining = maxAttempts - attempt;
                if (remaining <= 2) {
                    System.out.println("\nAttempts left: " + remaining);
                }
            }

        }

        // If the flag is still false, all 3 attempts failed
        if (!isLoggedIn) {
            System.out.println("Account Locked!");
        }


        scanner.close();

    }
}
