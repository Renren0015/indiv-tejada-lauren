package com.joysistvi.s07.discussion;

import java.util.Scanner;

public class DoWhileLoopStatement {

    public static void main(String[] args) {
        //

        Scanner scanner = new Scanner(System.in);
        int choice;
        do { // do-while runs the block AT LEAST once
            // Program that keeps showing the ATM menu until the user chooses to EXIT
            System.out.println("\n*** ATM MENU ***");
            System.out.println("1. Create balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("0. Exit");

            System.out.println("Enter your choice: ");
            choice = scanner.nextInt();

            //
            // Modern switch expression: It returns a value that we store in 'message'
            // -> means 'if the choice matches, give the value'
            // No 'break' needed
            String message = switch (choice) {
                case 1 -> "Check balance selected";
                case 2 -> "Withdraw selected";
                case 3 -> "Deposit selected";
                case 0  -> "Exiting.... Thank you!";
                default -> "Invalid Option";
            };

            System.out.println(message);

        } while (choice != 0);

        scanner.close();

        /*int i = 0;


        do {
            System.out.println(i);
            i++;
        } while (i <= 10);

        System.out.println("Do While Loop ends.");*/
    }
}
