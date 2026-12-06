package com.joysistvi.s06.activity;

import java.util.Scanner;

public class DecisionMaking_Activity {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double totalPayment = 0;

        while (true) {

            System.out.println("\n-------------CROCODILE SERVICE SYSTEM-------------");
            System.out.println("                     Dial 67");
            System.out.println("           Enter USSD Code (0 to EXIT)");
            System.out.println("--------------------------------------------------\n");
            String ussdCode = sc.nextLine();

            if (ussdCode.equals("0")) {
                System.out.println("\n-------------CROCODILE SERVICE SYSTEM-------------\n");
                System.out.println("FINAL TOTAL PAYMENT ---------------- P" + totalPayment);
                System.out.println("\n--------------------------------------------------");
                break;
            }

            if (!ussdCode.equals("67")) {
                System.out.println("\n     ENGKKK!!! ENGKKK!!! MALIII \"67\" NGANIIII");
                continue;
            }

            System.out.println("\n---------------ANG ATING MGA SERBISYO-------------\n");
            System.out.println("[1] REGULAR SERVICE ------------------------ P150");
            System.out.println("[2] EXPRESS SERVICE ------------------------ P300");
            System.out.println("[3] PRIORITY/VIP SERVICE ------------------- P500");
            System.out.println("[4] EMERGENCY SERVICE ---------------------- P1000");
            System.out.println("[5] SUPER VIP SERVICE ---------------------- P5000");

            System.out.print("\n------------CHOOSE YOUR SERVICE (1-5)-------------\n\n");

            int choice = sc.nextInt();

            String service = "";
            String serviceName = "";
            String description = "";
            double price = 0;


            for (int x = 1; x <= 5; x++) {

                if (choice == x) {

                    if (x == 1) {
                        service = "Regular Service";
                        description = "Karaniwang serbisyo para sa mga \n" +
                                "mamamayang Pilipino. May standard\n" +
                                "processing fee at normal\n" +
                                "na oras ng paghihintay.";
                        price = 150;
                    }
                    else if (x == 2) {
                        service = "Express Service";
                        description = "Mas mabilis na pagproseso ng\n" +
                                "transaksyon. Para sa mga customer\n" +
                                "na ayaw pumila nang matagal.";
                        price = 300;
                    }
                    else if (x == 3) {
                        service = "Priority/VIP Service";
                        description = "Prayoridad ang pag-asikaso sa\n" +
                                "iyong transaksyon. May espesyal na\n" +
                                "assistance para sa mga VIP customer.";
                        price = 500;
                    }
                    else if (x == 4) {
                        service = "Emergency Service";
                        description = "Pangalawa sa pinakamabilis na\n" +
                                "pagproseso ng transaksyon. Para lamang\n" +
                                "sa may mga kaagapang Emergency na\n" +
                                "mamamayang Pilipino.";
                        price = 1000;
                    }
                    else {
                        service = "Super VIP Service";
                        description = "Pinakamataas na antas ng serbisyo.\n" +
                                "May VIP assistance, priority processing,\n" +
                                "at espesyal na accommodation.";
                        price = 5000;
                    }

                }

            }

            if (choice < 1 || choice > 5) {
                System.out.println("\n    ENGKKK!!! ENGKKK!!! MALIII \"1-5\" NGANIIII");
                sc.nextLine();
                continue;
            }

            System.out.println("\n----------CHOOSE ESSENTIAL SERVICE OPTION---------\n");
            System.out.println("[1] HEALTHCARE & MEDICAL");
            System.out.println("[2] EMERGENCY & DISASTER RESPONSE");
            System.out.println("[3] FOOD & SOCIAL WELFARE");
            System.out.println("[4] BASIC UTILITIES & INFRASTRUCTURE\n");


            System.out.print("-------ENTER ESSENTIAL SERVICE OPTION (1-4)-------\n\n");
            int option = sc.nextInt();


            if (option >= 1 && option <= 4) {

                for (int y = 1; y <= 4; y++) {

                    if (option == y) {

                        if (y == 1) {
                            serviceName = "Healthcare & Medical";
                        }
                        else if (y == 2) {
                            serviceName = "Emergency & Disaster Response";
                        }
                        else if (y == 3) {
                            serviceName = "Food & Social Welfare)";
                        }
                        else {
                            serviceName = "Basic Utilities & Infrastructure";
                        }

                    }

                }


            }
            else {
                System.out.println("\n     ENGKKK!!! ENGKKK!!! MALIII \"1-4\" NGANIIII");
                sc.nextLine();
                continue;
            }


            System.out.println("\n------------------SERVICE DETAILS-----------------\n");
            System.out.println("Service: " + service);
            System.out.println("Description: " + description);
            System.out.println("Essential Service Name: " + serviceName);
            System.out.println("Price: P" + price);

            System.out.println("\n[1] CONTINUE");
            System.out.println("[2] CANCEL \n");

            System.out.print("-----------------ENTER YOUR CHOICE----------------\n\n");
            int choice2 = sc.nextInt();
            sc.nextLine();

            if (choice2 == 2) {
                System.out.println("TRANSACTION CANCELLED!!!!");
                continue;
            }

            if (choice2 != 1) {
                System.out.println("\n    ENGKKK!!! ENGKKK!!! MALIII \"1-2\" NGANIIII\n");
                continue;
            }


            System.out.print("\nPangalan: ");
            String clientName = sc.nextLine();

            System.out.print("\nValid ID: ");
            String validID = sc.nextLine();

            System.out.print("\nID Number: ");
            String idNumber = sc.nextLine();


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

            System.out.println("\n[1] NEW TRANSACTION");
            System.out.println("[2] EXIT");

            System.out.print("\n-----------------ENTER YOUR CHOICE----------------\n\n");
            String anotherTransaction = sc.nextLine();

            if (anotherTransaction.equals("2")) {
                System.out.println("\nSALAMAT SA KABAN NG BAYAN");
                System.out.println("FINAL TOTAL PAYMENT ---------------- P" + totalPayment);
                System.out.println("\n--------------------------------------------------");
                break;
            }
            else if (anotherTransaction.equals("1")) {
                System.out.println("\n-------------STARTING NEW TRANSACTION-------------");
            }
            else {
                System.out.println("\n    ENGKKK!!! ENGKKK!!! MALIII \"1-2\" NGANIIII\n");
            }

        }

        sc.close();

    }
}
