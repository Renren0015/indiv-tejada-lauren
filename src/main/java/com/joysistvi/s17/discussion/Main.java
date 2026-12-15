package com.joysistvi.s17.discussion;

public class Main {

    enum Role {

        // Enum inside the class
        TRAINEE,
        TRAINER,
        ADMIN

    }



    public static void main(String[] args) {

        // Invoke an enum values

        // Loop through an enum

        for (Role role : Role.values()) {
            System.out.println(role);
        }







        /*System.out.println(Day.FRIDAY);
        System.out.println(Role.TRAINEE);

        // AUTHENTICATION
        // AUTHORIZATION
        int role = 2;

        if (role == 1) {
            System.out.println(Role.TRAINEE);
            // TRAINEE DASHBOARD
        } else if (role == 2) {
            System.out.println(Role.ADMIN);
        } else if (role == 3) {
            System.out.println(Role.TRAINER);
        } else {
            System.out.println("Invalid Credential.");
        }*/



    }


}
