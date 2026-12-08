package com.joysistvi.s10.activity;

import java.util.Scanner;

public class LoginProgram_Activity {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String registeredEmail = "";
        String registeredPassword = "";

        while (true) {

            System.out.println("\n----------Login Program System----------");
            System.out.println("          Press 1 to REGISTER");
            System.out.println("            Press 2 to LOGIN");
            System.out.println("            Press 0 to EXIT");
            System.out.println("----------------------------------------\n");
            System.out.print("Press the number: ");

            String pressCodes = sc.nextLine();

            if (pressCodes.equals("1")) {

                if (!registeredEmail.equals("")) {
                    System.out.println("\nYou Already Have an Account!");

                } else {

                    System.out.println("\n----------------REGISTER----------------");

                    System.out.print("\nEnter your Email: ");
                    registeredEmail = sc.nextLine();

                    System.out.print("Enter your Password: ");
                    registeredPassword = sc.nextLine();

                    System.out.println("\nRegistration Successful!");
                    System.out.println("You Can Now LOGIN.");

                }

            } else if (pressCodes.equals("2")) {

                if (registeredEmail.equals("")) {

                    System.out.println("\nYou Don't Have an Account Yet.");
                    System.out.println("Please Register First.");

                } else {

                    System.out.println("\n-----------------LOGIN-----------------");

                    int attempts = 3;

                    while (attempts > 0) {

                        System.out.print("\nEnter your Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter your Password: ");
                        String password = sc.nextLine();

                        if (email.equals(registeredEmail) &&
                                password.equals(registeredPassword)) {

                            System.out.println("\nLogin Successful!");
                            System.out.println("Welcome to Login Program System!");
                            break;

                        } else {

                            attempts--;

                            System.out.println("\nInvalid Email or Password!");

                            if (attempts > 0) {
                                System.out.println("You Have " + attempts +
                                        " Attempt(s) Remaining.");
                            } else {
                                System.out.println("You Have Reached the Maximum Attempts!");
                                System.out.println("\n         Returning To Main Menu");
                            }

                        }
                    }
                }

            } else if (pressCodes.equals("0")) {

                System.out.println("\n                EXITING");
                System.out.println("----------------------------------------");
                break;

            } else {

                System.out.println("\n                INVALID");
                System.out.println("       Please select 1, 2, or 0.");

            }

        }

        sc.close();

    }
}
