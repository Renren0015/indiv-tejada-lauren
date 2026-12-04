package com.joysistvi.s05.activity;

public class AgeCategorizer_Activity {

    public static void main(String[] args) {

        int age = 24, age2 = 34, age3 = 64, age4 = 14, age5 = 4, age6 = 2;

        System.out.println("=========================================");
        System.out.println("        AGE CATEGORIZER ACTIVITY         ");
        System.out.println("=========================================");

        categorizeAge(age);
        categorizeAge(age2);
        categorizeAge(age3);
        categorizeAge(age4);
        categorizeAge(age5);
        categorizeAge(age6);

        System.out.println("=========================================");
    }

    public static void categorizeAge(int age) {

        String category = "";

        if (age < 0 || age > 100) {
            System.out.println("Age: " + age);
            System.out.println("Category: Invalid Age");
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

        System.out.println("Age: " + age);
        System.out.println("Category: " + category);
        System.out.println("=========================================");
    }
}