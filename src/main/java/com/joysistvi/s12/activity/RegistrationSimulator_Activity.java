
package com.joysistvi.s12.activity;

import java.util.Scanner;

public class RegistrationSimulator_Activity {


    static Scanner sc = new Scanner(System.in);
    static double totalPayment = 0;

    static String service = "";
    static String serviceName = "";
    static String description = "";
    static double price = 0;

    // Main Method
    public static void main(String[] args) {

        dialCode();
        sc.close();
    }

    // #1 Dial USSD Code
    static void dialCode() {


        while (true) {

            clearScreen();
            // 1.1 USSD Code to Enter Crocodile System
            System.out.println("\n-------------CROCODILE SERVICE SYSTEM-------------");
            System.out.println("                     Dial 67");
            System.out.println("           Enter USSD Code (0 to EXIT)");
            System.out.println("--------------------------------------------------\n");

            String ussdCode = getStringInput("Enter USSD Code: ");

            if (ussdCode.equals("0")) {
                displayFinalPayment();
                return;
            }

            if (!ussdCode.equals("67")) {

                System.out.println("\n     ENGKKK!!! ENGKKK!!! MALIII \"67\" NGANIIII");
                continue;

            }

            // 1.2 Display Main Menu
            mainMenu();

            // 1.3 Display Essential Service Menu
            essentialServiceMenu();

            // 1.4 Display Service Details
            displayServiceDetails();

            // 1.5 Confirm Transaction(Continue or Cancel)
            if (!confirmTransaction()) {
                System.out.println("\nRETURNING TO SERVICE MENU..........");
                continue;
            }

            // 1.6 Client Info.
            getClientInformation();

            // 1.7 New Transaction Menu
            if (!transactionMenu()) {
                return;
            }
        }
    }

    // #2 Main Menu Service
    static void mainMenu() {

        clearScreen();
        System.out.println("\n---------------ANG ATING MGA SERBISYO-------------\n");
        System.out.println("[1] REGULAR SERVICE ------------------------ P150");
        System.out.println("[2] EXPRESS SERVICE ------------------------ P300");
        System.out.println("[3] PRIORITY/VIP SERVICE ------------------- P500");
        System.out.println("[4] EMERGENCY SERVICE ---------------------- P1000");
        System.out.println("[5] SUPER VIP SERVICE ---------------------- P5000");

        while (true) {

            int choice = getInput("\n------------CHOOSE YOUR SERVICE (1-5)-------------\n\n");

            switch (choice) {

                case 1:
                    service = "Regular Service";
                    description = "Karaniwang serbisyo para sa mga \n" +
                            "mamamayang Pilipino. May standard\n" +
                            "processing fee at normal\n" +
                            "na oras ng paghihintay.";
                    price = 150;
                    return;

                case 2:
                    service = "Express Service";
                    description = "Mas mabilis na pagproseso ng\n" +
                            "transaksyon. Para sa mga customer\n" +
                            "na ayaw pumila nang matagal.";
                    price = 300;
                    return;

                case 3:
                    service = "Priority/VIP Service";
                    description = "Prayoridad ang pag-asikaso sa\n" +
                            "iyong transaksyon. May espesyal na\n" +
                            "assistance para sa mga VIP customer.";
                    price = 500;
                    return;

                case 4:
                    service = "Emergency Service";
                    description = "Pangalawa sa pinakamabilis na\n" +
                            "pagproseso ng transaksyon. Para lamang\n" +
                            "sa may mga kaagapang Emergency na\n" +
                            "mamamayang Pilipino.";
                    price = 1000;
                    return;

                case 5:
                    service = "Super VIP Service";
                    description = "Pinakamataas na antas ng serbisyo.\n" +
                            "May VIP assistance, priority processing,\n" +
                            "at espesyal na accommodation.";
                    price = 5000;
                    return;

                default:
                    System.out.println("\n    ENGKKK!!! ENGKKK!!! MALIII \"1-5\" NGANIIII");
            }
        }
    }

    // #3 Essential Service Menu
    static void essentialServiceMenu() {

        clearScreen();
        System.out.println("\n----------CHOOSE ESSENTIAL SERVICE OPTION---------\n");
        System.out.println("[1] HEALTHCARE & MEDICAL");
        System.out.println("[2] EMERGENCY & DISASTER RESPONSE");
        System.out.println("[3] FOOD & SOCIAL WELFARE");
        System.out.println("[4] BASIC UTILITIES & INFRASTRUCTURE\n");

        while (true) {

            int choice2 = getInput("-------ENTER ESSENTIAL SERVICE OPTION (1-4)-------\n\n");

            switch (choice2) {

                case 1:
                    serviceName = "Healthcare & Medical";
                    return;

                case 2:
                    serviceName = "Emergency & Disaster Response";
                    return;

                case 3:
                    serviceName = "Food & Social Welfare";
                    return;

                case 4:
                    serviceName = "Basic Utilities & Infrastructure";
                    return;

                default:
                    System.out.println("\n     ENGKKK!!! ENGKKK!!! MALIII \"1-4\" NGANIIII");
            }
        }
    }

    // #4 Display Service Details
    static void displayServiceDetails() {

        clearScreen();
        System.out.println("\n------------------SERVICE DETAILS-----------------\n");
        System.out.println("Service: " + service);
        System.out.println("Description: " + description);
        System.out.println("Essential Service Name: " + serviceName);
        System.out.println("Price: P" + price);
    }

    // #5 Confirm Transaction
    static boolean confirmTransaction() {

        clearScreen();
        System.out.println("\n[1] CONTINUE");
        System.out.println("[2] CANCEL \n");

        while (true) {

            int choice = getInput("-----------------ENTER YOUR CHOICE----------------\n\n");

            if (choice == 1) {
                return true;
            }

            if (choice == 2) {
                System.out.println("TRANSACTION CANCELLED!!!!");
                return false;
            }

            System.out.println("\n    ENGKKK!!! ENGKKK!!! MALIII \"1-2\" NGANIIII\n");
        }
    }

    // #6 Client Info.
    static void getClientInformation() {

        clearScreen();
        String clientName = getStringInput("\nPangalan: ");

        String validID = getStringInput("\nValid ID: ");

        String idNumber = getStringInput("\nID Number: ");

        printReceipt(clientName, validID, idNumber);
    }

    // #7 Receipt
    static void printReceipt(String clientName, String validID, String idNumber) {

        clearScreen();
        totalPayment += price;

        System.out.println("\n----------------------RESIBO----------------------\n");
        System.out.println("Pangalan: " + clientName);
        System.out.println("Valid ID: " + validID);
        System.out.println("ID Number: " + idNumber);
        System.out.println("Service: " + service);
        System.out.println("Service Name: " + serviceName);
        System.out.println("Price: P" + price);
        System.out.println("Total Payment: P" + totalPayment);

        System.out.println("\nSA AMIN, WALANG IMPOSIBLE!");
        System.out.println("BASTA MAY EXTRA BUDGET\n");
        System.out.println("ANG SERBISYO AY PARA SA LAHAT,");
        System.out.println("PERO ANG VIP AY MAS MAUUNA!");

        System.out.println("\n---------------------THANK YOU--------------------");
    }

    // #8 New Transaction Menu or Exit
    static boolean transactionMenu() {

        clearScreen();
        System.out.println("\n[1] NEW TRANSACTION");
        System.out.println("[2] EXIT");

        while (true) {

            String choice = getStringInput("\n-----------------ENTER YOUR CHOICE----------------\n\n");

            if (choice.equals("1")) {

                System.out.println("\n-------------STARTING NEW TRANSACTION-------------");

                return true;
            }

            if (choice.equals("2")) {

                System.out.println("\nSALAMAT SA KABAN NG BAYAN");
                displayFinalPayment();

                return false;
            }

            System.out.println("\n    ENGKKK!!! ENGKKK!!! MALIII \"1-2\" NGANIIII\n");
        }
    }

    // #9 Display Final Payment
    static void displayFinalPayment() {

        clearScreen();
        System.out.println("\n-------------CROCODILE SERVICE SYSTEM-------------\n");
        System.out.println("FINAL TOTAL PAYMENT ---------------- P" + totalPayment);
        System.out.println("\n--------------------------------------------------");
    }

    // #10 Exception
    static int getInput(String prompt) {

        while (true) {

            System.out.print(prompt);
            String input = sc.nextLine().trim();

            try {
                return Integer.parseInt(input);
            }
            catch (Exception e) {

                System.out.println("\n    INVALID INPUT! PLEASE ENTER A NUMBER.\n");
            }
        }
    }

    // #11 String Scanner Input
    static String getStringInput(String message) {

        System.out.print(message);
        return sc.nextLine().trim().toUpperCase();
    }

    // #12 Clears the terminal using ANSI escape codes
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
