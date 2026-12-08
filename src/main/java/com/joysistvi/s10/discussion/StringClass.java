package com.joysistvi.s10.discussion;

import java.util.Locale;
import java.util.Scanner;

public class StringClass {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String access;
        while (true) {
            System.out.print("Enter role(admin/trainer/trainee): ");
            String role = scanner.nextLine().trim();

            // toUpperCase() converts the input to ALL CAPS first


            if(role.equalsIgnoreCase("ADMIN")){
                access = "Full access: manage users, and attendance";
                break;
            } else if(role.equalsIgnoreCase("TRAINER")){
                access = "Can record activities";
                break;
            } else if(role.equalsIgnoreCase("TRAINEE")){
                access = "Can view own submit activity and check result";
                break;
            } else {
                access = "NO access";
            }
        }
        // RBAC -> Role Based Access Control
        // Program that identifies the access level of a role typed by the user


        System.out.println(access);
        scanner.close();

        /*String access = switch (role.toUpperCase()) {
            case "ADMIN" -> "Full access: manage users, and attendance";
            case "TRAINER" -> "Can record activities";
            case "TRAINEE" -> "Can view own submit activity and check result";
            default -> "NO access";
        };*/



        /*String middleName = "Winter";

        char middleInitial = middleName.charAt(0);

        // method chaining
        System.out.println("Enter Y to proceed");


        System.out.println(middleName.length());

        */
    }
}
