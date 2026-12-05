package com.joysistvi.s07.activity;

import java.util.Scanner;

public class MultiplicationTableScanner_Activity {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        while (true) {


            System.out.print("\nIlagay ang \"0\" kung gusto mong lumisan" +
                    "\nIlagay ang iyong numerong \nnapili from 1-10 lang: ");

            int itIsYourChoice = sc.nextInt();


            if (itIsYourChoice == 0) {
                System.out.println("\nARIGATO GOZAIMASU <3");
                break;
            }


            if (itIsYourChoice < 1 || itIsYourChoice > 10) {
                System.out.println("\nMALIIII! 1 to 10 NGANIII!!!\nENGKK ENGGKK! " +
                        "ENGOT!!!\nILAGAYY MO ULIT!!!");
                continue;
            }


            System.out.println("\nMultiplication Table of " + itIsYourChoice);

            for (int number = 1; number <= 10; number++) {
                System.out.println(itIsYourChoice + " x " + number + " = "
                        + (itIsYourChoice * number));
            }
        }

        sc.close();

    }
}
