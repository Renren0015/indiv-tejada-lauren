
package com.joysistvi.s13.activity;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("*** User Registration ***");
        System.out.println("Please enter the details below:\n");

        System.out.print("Enter first name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter middle name: ");
        String middleName = sc.nextLine();

        System.out.print("Enter last name: ");
        String lastName = sc.nextLine();

        System.out.print("Enter address: ");
        String address = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        UserAccount userAccount = new UserAccount(
                firstName,
                middleName,
                lastName,
                address,
                email,
                password
        );

        System.out.println();
        System.out.println(userAccount);

        sc.close();
    }
}
