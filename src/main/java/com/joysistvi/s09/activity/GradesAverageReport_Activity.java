package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Number of Students: ");
        int numberOfStudents = scanner.nextInt();

        System.out.print("Enter Number of Subjects: ");
        int numberOfSubjects = scanner.nextInt();

        String[] subjectNames = new String[numberOfSubjects];
        String[] studentNames = new String[numberOfStudents];

        double[][] grades = new double[numberOfStudents][numberOfSubjects];

        System.out.println("\nEnter Subject Names: ");

        for(int column = 0; column < numberOfSubjects; column++){
            System.out.print("Subject " + (column + 1) + ": ");
            subjectNames[column] = scanner.next();
        }

        for (int row = 0; row < numberOfStudents; row++){
            System.out.print("\nName of Student  " + (row + 1) + ": ");
            studentNames[row] = scanner.next();

            System.out.println("Enter Grades for Each Subject: ");

            for(int column = 0; column < numberOfSubjects; column++){
                System.out.print(subjectNames[column] + ": ");
                grades[row][column] = scanner.nextDouble();
            }
        }

        System.out.println("\nGrades Report");

        System.out.print("+---------------+");

        for(int column = 0; column < numberOfSubjects; column++){
            System.out.print("----------+");
        }

        System.out.println("-----------+");

        System.out.printf("| %-13s |", "Student");

        for (int column = 0; column < numberOfSubjects; column++) {
            System.out.printf(" %-8s |", subjectNames[column]);
        }

        System.out.printf(" %-9s |%n", "Average");

        System.out.print("+---------------+");

        for (int column = 0; column < numberOfSubjects; column++){
            System.out.print("----------+");
        }

        System.out.println("-----------+");

        for (int row = 0; row < numberOfStudents; row++) {

            double total = 0;

            System.out.printf("| %-13s |", studentNames[row]);

            for (int column = 0; column < numberOfSubjects; column++) {

                System.out.printf(" %-8.0f |", grades[row][column]);

                total += grades[row][column];
            }

            double average = total / numberOfSubjects;

            System.out.printf(" %-9.2f |%n", average);
        }

        System.out.print("+---------------+");

        for (int column = 0; column < numberOfSubjects; column++) {
            System.out.print("----------+");
        }

        System.out.println("-----------+");


        scanner.close();


    }
}
