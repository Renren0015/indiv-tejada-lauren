package com.joysistvi.s05.activity;

public class AgeCategorizer_Activity {

    public static void main(String[] args) {

        int age = 24;
        String category = "";

        if (age < 0 || age > 100) {
            System.out.println("=========================================");
            System.out.println("        AGE CATEGORIZER ACTIVITY         ");
            System.out.println("=========================================");
            System.out.println("Invalid Age");
            System.out.println("=========================================");
            return;
        }

        if (age >= 60) {
            category = "Senior";
        } else if (age >= 30) {
            category = "Adult";
        } else if (age >= 20) {
            category = "Young Adult";
        } else if (age >= 13) {
            category = "Teenager";
        } else if (age >= 3) {
            category = "Child";
        } else {
            category = "Baby";
        }

        System.out.println("=========================================");
        System.out.println("        AGE CATEGORIZER ACTIVITY         ");
        System.out.println("=========================================");
        System.out.println("Age: " + age);
        System.out.println("Category: " + category );
        System.out.println("=========================================");
    }
}
