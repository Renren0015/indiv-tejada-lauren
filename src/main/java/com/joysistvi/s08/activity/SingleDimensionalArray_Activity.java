package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[5];
        int sum = 0;


        for  (int i = 0; i < numbers.length; i++) {
            System.out.println("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
            sum += numbers[i];

        }

        for (int i = 0; i < numbers.length - 1; i++) {
            for (int x = 0; x < numbers.length - 1 - i; x++) {

                if (numbers[x] > numbers[x + 1]) {
                    int lowOrhigh = numbers[x];
                    numbers[x] = numbers[x + 1];
                    numbers[x + 1] = lowOrhigh;
                }
            }
        }

        System.out.println("\nNumbers entered: ");

        for (int number : numbers) {
            System.out.print(number + " ");
        }

        System.out.println("\n\nSum: " + sum);

        double average = (double) sum / numbers.length;
        System.out.println("Average: " + average);

        System.out.println("Highest number: " + numbers[4]);

        System.out.println("Lowest number: " + numbers[0]);

        scanner.close();
    }
}
