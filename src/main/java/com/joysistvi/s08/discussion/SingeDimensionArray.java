package com.joysistvi.s08.discussion;

import java.util.Scanner;

public class SingeDimensionArray {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        /*//                  0       1     2        3       4   -> indices
        String[] cars = {"Sedan", "SUV", "EV", "Pickup", "Van"};

        System.out.println(cars[0]);

        System.out.println(cars.length); // get the length of an array

        System.out.println(cars.length - 1); // get the maximum index position
        // System.out.println(cars[5]);

        // Traverse an array using for loop
        for  (int i = 0; i < cars.length; i++) {
            System.out.println(cars[i]);
        }

        // Traverse an array using for-each loop
        for (String car : cars) {
            System.out.println(car);
        }*/

        // Declare an array with specified size only
        int[] numbers = new int[5];
        /*numbers[0] = 1;
        numbers[1] = 2;*/

        // Accept an array for an array using Scanner
        for  (int i = 0; i < numbers.length; i++) {
            System.out.println("Enter number #" + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        System.out.println("\nPrinting all the numbers:");

        for (int number : numbers) {
            System.out.print(number + " ");
        }

        scanner.close();


    }
}
