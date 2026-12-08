package com.joysistvi.s11.activity;

import java.util.Scanner;

public class MathMethods_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int choice;
        char again;

        do {

            System.out.println("\n-----------JAVA MATH METHODS-----------");
            System.out.println("1.  Math.abs()");
            System.out.println("2.  Math.max()");
            System.out.println("3.  Math.min()");
            System.out.println("4.  Math.pow()");
            System.out.println("5.  Math.sqrt()");
            System.out.println("6.  Math.round()");
            System.out.println("7.  Math.ceil()");
            System.out.println("8.  Math.floor()");
            System.out.println("9.  Math.random()");
            System.out.println("10. Math.exp()");
            System.out.println("---------------------------------------");

            System.out.print("Choose a Math method (1-10): ");
            choice = scanner.nextInt();

            System.out.println("---------------------------------------");

            switch (choice) {

                case 1:
                    System.out.println("Kinoconvert yung Negative \nNumber into positive\n");
                    System.out.print("Enter a number\n(ex:\"-15\"): ");
                    double absNum = scanner.nextDouble();


                    System.out.println("\nMath.abs: " + Math.abs(absNum));
                    break;

                case 2:
                    System.out.println("Hinahanap niya yung Largest Number\nsa nilagay mong input\n");
                    System.out.print("Enter first number\n(ex:\"-15\", \"20\", \"99.5\"): ");
                    double maxNum1 = scanner.nextDouble();

                    System.out.print("Enter second number\n(ex:\"-15\", \"20\", \"99.5\"): ");
                    double maxNum2 = scanner.nextDouble();


                    System.out.println("\nMath.max(): " +
                            Math.max(maxNum1, maxNum2));
                    break;

                case 3:
                    System.out.println("Hinahanap niya naman yung Lowest Number\nsa nilagay mong input\n");
                    System.out.print("Enter first number\n(ex:\"-15\", \"20\", \"99.5\"): ");
                    double minNum1 = scanner.nextDouble();

                    System.out.print("Enter second number\n(ex:\"-15\", \"20\", \"99.5\"): ");
                    double minNum2 = scanner.nextDouble();


                    System.out.println("\nMath.min(): " +
                            Math.min(minNum1, minNum2));
                    break;

                case 4:
                    System.out.println("Ginagamit para itaas ang specific \nnumber(base) sa exponent ng 2nd \nspecific number\n");
                    System.out.print("Enter the base number\n(ex:\"-15\", \"20\", \"99.5\"): ");
                    double base = scanner.nextDouble();

                    System.out.print("Enter the exponent\n(ex:\"-15\", \"20\", \"99.5\"): ");
                    double exponent = scanner.nextDouble();


                    System.out.println("\nMath.pow(): " +
                            Math.pow(base, exponent));
                    break;

                case 5:
                    System.out.println("Ginagamit para makuha ang Square Root \nof a number. Example ay " +
                            "tinatanong nito \nkung ano ang number multiplied by \nitself equals 64?\n");
                    System.out.print("Enter a number\n(ex:\"-15=NaN\", \"20\", \"99.5\"): ");
                    double sqrtNum = scanner.nextDouble();


                    System.out.println("\nMath.sqrt(): " +
                            Math.sqrt(sqrtNum));
                    break;

                case 6:
                    System.out.println("Rounds a Decimal Number sa nearest \n" +
                            "whole number niya. Decimal values \n" +
                            "of 0.5 or higher round up at yung\nvalues below 0.4 is round down.\n");
                    System.out.print("Enter a decimal number\n(ex:\"-15.2\", \"20.7\", \"99.5\"): ");
                    double roundNum = scanner.nextDouble();


                    System.out.println("\nMath.round(): " +
                            Math.round(roundNum));
                    break;

                case 7:
                    System.out.println("Nagra-round up ng isang Decimal \n" +
                            "Number papunta sa pinakamalapit \n" +
                            "at mas mataas na whole\n" +
                            "number (integer).\n");
                    System.out.print("Enter a decimal number\n(ex:\"-15.2\", \"20.7\", \"99.5\"): ");
                    double ceilNum = scanner.nextDouble();


                    System.out.println("Math.ceil(): " +
                            Math.ceil(ceilNum));
                    break;

                case 8:
                    System.out.println("Nagra-round down ng isang Decimal \n" +
                            "Number papunta sa pinakamalapit \n" +
                            "at mas mataas na whole\n" +
                            "number (integer).\n");
                    System.out.print("Enter a decimal number\n(ex:\"-15.2\", \"20.7\", \"99.5\"): ");
                    double floorNum = scanner.nextDouble();


                    System.out.println("Math.floor(): " +
                            Math.floor(floorNum));
                    break;

                case 9:
                    System.out.println("Usually generates a random decimal\n" +
                            "na mas malaki o katumbas ng 0.0 at\n" +
                            "mas mababa sa 1.0. Pero since specific\n" +
                            "number yung i-input natin dito\n" +
                            "ayun lang muna yung gi-generate niya\n");
                    System.out.print("Enter minimum number\n(ex:\"-15.2\", \"20.7\", \"99.5\"): ");
                    int min = scanner.nextInt();

                    System.out.print("Enter maximum number\n(ex:\"-15.2\", \"20.7\", \"99.5\"): ");
                    int max = scanner.nextInt();

                    if (min <= max) {
                        int randomNum = (int)(Math.random() * (max - min + 1)) + min;


                        System.out.println("\nMath.random(): " + randomNum);
                    } else {
                        System.out.println("\nInvalid!!!");
                    }

                    break;

                case 10:
                    System.out.println("Kinukwenta niya yung halaga ng\n" +
                            "Euler's Number(e) na humigit-kumulang\n" +
                            "2.71828 na tinataas sa specific\n" +
                            "exponent na ibinigay mo (e²).\n");
                    System.out.print("Enter a number\n(ex:\"-15.2\", \"20.7\", \"99.5\"): ");
                    double expNum = scanner.nextDouble();


                    System.out.println("Math.exp(): " +
                            Math.exp(expNum));
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1-10.");
            }


            System.out.println("---------------------------------------");

            System.out.print("\nDo you want to use \nanother Math method? (Type \"Yes/Y\"): ");
            again = scanner.next().charAt(0);

        } while (again == 'Y' || again == 'y');

        System.out.println("\nThank you for using JAVA MATH METHODS!");
        System.out.println("---------------------------------------");



        scanner.close();

        /*Math.abs() — Returns the absolute value of a number.
        Math.max() — Returns the greater of two values.
        Math.min() — Returns the smaller of two values.
        Math.pow() — Raises a number to a specified power.
        Math.sqrt() — Returns the square root of a number.
        Math.round() — Rounds a decimal value to the nearest whole number.
        Math.ceil() — Rounds a decimal value up to the smallest whole-number value greater than or equal to it.
        Math.floor() — Rounds a decimal value down to the largest whole-number value less than or equal to it.
        Math.random() — Returns a random double greater than or equal to 0.0 and less than 1.0.
        Math.exp() — Calculates the exponential function e raised to a value (e^x).*/


    }
}
