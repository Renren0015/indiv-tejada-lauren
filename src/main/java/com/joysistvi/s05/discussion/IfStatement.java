package com.joysistvi.s05.discussion;

import java.util.Scanner;

public class IfStatement {

    public static void main(String[] args) {

        // Program that identifies grades equivalent letter
        // Validation

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter grade: ");
        int grade = sc.nextInt();

        //Guard Clause or Early Exit

        String remark = "";

        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade");
            return;
        }

        if (grade >= 90) { // 90 - 100
            remark = "A";
        } else if (grade > 80) { // 80 - 89
            remark = "B";
        } else if (grade >= 75) { // 75 - 79
            remark = "C";
        } else {
            remark = "F"; // 74 below
        }
        System.out.println("Remark: " + remark);

        /*
        int grade = 105;

        String remark = "";

        //Nested Statement
        if (grade >= 0 || grade <= 100) {

            // Inner If Statement
            if (grade >= 90) { // 90 - 100
                remark = "A";
            } else if (grade > 80) { // 80 - 89
                remark = "B";
            } else if (grade >= 75) { // 75 - 79
                remark = "C";
            } else {
                remark = "F"; // 74 below
            }

            System.out.println("Remark: " + remark);

        } else {
            System.out.println("Invalid Grade");
        }*/

    }
}
        /*
        Find the Maximum of Two Numbers
        int num = 50, num2 = 24;

        int max = (num > num2) ? num : num2;
        System.out.println(max);
        */

        /*
        int x = -100;

        String result = "";
                if (x < 0) {
        result = "Negative";
                } else {
        result = "Positive";
        }

        System.out.println(result + " Number");

        */

        /*
        Identify if the number is positive or negative
        int x = 50;
        String result = (x > 0) ? "Positive"  : "Negative";

        System.out.println(result + " Number");
         */

        /*
        // Simple If
        int num = 50, num2 = 51;
        int x;

        if (num > num2) {
            x = num;
        } else {
            x = num2;
        }

        System.out.println(x);

         */
