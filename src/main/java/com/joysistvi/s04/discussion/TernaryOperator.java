package com.joysistvi.s04.discussion;

public class TernaryOperator {

    public static void main(String[] args) {
        // syntax ternary operator
        // (condition) ? true block : false block;

        // Find the maximum of two numbers
        int num = 50, num2 = 24;

        int max = (num > num2) ? num : num2;
        System.out.println(max);

        // Identify if the number is positive or negative
        int x = 50;
        String result = (x > 0) ? "Positive"  : "Negative";

        System.out.println(result + " Number");
    }
}
