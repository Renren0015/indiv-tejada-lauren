package com.joysistvi.s07.discussion;

public class ForLoopStatement {

    public static void main(String[] args) {
        // Syntax
        /*
            for (initialization; condition; inc/dec) {
                statement / body of loop
            }
         */

        // Program that computes the sum of the two numbers from 1 to 10
        int sum = 0; // variable that will store the sum
        // It starts at 0 and is declared OUTSIDE the loop so it keeps its value
        for (int i = 1; i < 11; i++) {
            // Add the current value of i to the sum
            // sum = sum + 1;
            sum += i;
            // i = i -> sum = 1
            // i = 2 -> sum = 3
            // i = 3 -> sum = 6 ..... and so on
        }

        // This line is OUTLINE the loop, so it runs only once, after the loop
        System.out.println("Sum: " + sum);

    }
}
