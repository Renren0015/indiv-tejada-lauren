package com.joysistvi.s09.discussion;

import java.util.Scanner;

public class MultiDimensionalArray {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int [][] numbers = { {1,2,3,4,5}, {6,7,8,9,10}, {2,4,6,8,10} };

        /*String[][] planets = {
                // 0           1          2           3
                {"Mercury", "Earth", "Venus", "Mars"}, // row 0
                {"Jupiter", "Saturn", "Uranus", "Neptune"} // row 1
        };*/

        System.out.println("Enter size of rows");
        int rowSize = scanner.nextInt();

        System.out.println("Enter size of columns");
        int columnSize = scanner.nextInt();

        scanner.nextLine(); // consume buffer


        String[][] planets = new String[rowSize][columnSize];
        for (int row = 0; row < planets.length; row++) {
            for (int column = 0; column < planets[row].length; column++) {
                System.out.println("Enter Planet[" + row + "][" + column + "]:");
                planets[row][column] = scanner.nextLine();
            }
            System.out.println();
        }

        /*String[][] planets = new String[2][4];
        for (int row = 0; row < planets.length; row++) {
            for (int column = 0; column < planets[row].length; column++) {
                System.out.println("Enter Planet[" + row + "][" + column + "]:");
                planets[row][column] = scanner.nextLine();
            }
            System.out.println();
        }*/


        //System.out.println(numbers[0][0]);
        /*System.out.println(planets[0][1]);
        System.out.println(planets[0][2]);
        System.out.println(numbers[1][4]);*/

        /*System.out.println(planets.length);
        System.out.println(numbers.length);
        System.out.println(numbers[0].length);*/


        /*System.out.println("Traversing a multi-dimensional array using nested for loop");
        for (int row = 0; row < planets.length; row++) {
            for (int column = 0; column < planets[row].length; column++) {
                System.out.println(planets[row][column]);
            }
            System.out.println();
        }*/

        System.out.println("\nTraversing a multi-dimensional array using nested for each loop");
        for (String[] row : planets) {
            for (String column : row) {
                System.out.println(column);
            }
            System.out.println();
        }

        /*for (int[] row : numbers) {
            for (int column : row) {
                System.out.println(column);
            }
            System.out.println();
        }*/

    }
}
