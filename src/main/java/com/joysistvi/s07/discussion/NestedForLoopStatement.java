package com.joysistvi.s07.discussion;

public class NestedForLoopStatement {

    public static void main(String[] args) {
        // Syntax of nested for loop
        /*
            for () {
                for () {
                }
            }

        */
        for (int i = 1; i <= 5; i++) { // outer loop
            System.out.println(i);

            // it runs fully 5 times
            //
            for (int j = 1; j <= 5; j++) { // inner loop
                System.out.println("\t" + j);
            }

        }

        System.out.println();

        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.print("* ");
            }
            System.out.println(); // new line
        }

        System.out.println();

        for (int rows = 1; rows <= 5; rows++) {
            for (int cols = 1; cols <= rows; cols++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}
