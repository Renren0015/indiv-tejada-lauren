package com.joysistvi.s03.activity;

public class ExpenseCalculator_Activity {

    public static void main(String[] args) {

        double income = 50000;
        double foodAllowance = 15000;
        double transportation = 2500;
        double rent = 4500;
        double utilityBill = 3500;

        double percentageFood = foodAllowance / income * 100;
        double percentageTransport = transportation / income * 100;
        double percentageRent = rent / income * 100;
        double percentageUtility = utilityBill / income * 100;

        double totalExpenses = foodAllowance + transportation + rent + utilityBill;
        double totalIncome = income - totalExpenses;

        System.out.println("=========================================");
        System.out.println("         MONTHLY EXPENSE BREAKDOWN       ");
        System.out.println("=========================================");
        System.out.printf("Total Income          : %.2f \n", income );
        System.out.println("-----------------------------------------");
        System.out.printf("Food Allowance        : %.1f%s\n", percentageFood, "%");
        System.out.printf("Transportation        : %.1f%s\n", percentageTransport, "%");
        System.out.printf("Rent                  : %.1f%s\n", percentageRent, "%");
        System.out.printf("Utility Bill          : %.1f%s\n", percentageUtility, "%");
        System.out.println("-----------------------------------------");
        System.out.printf("Total Expenses        : %.2f \n", totalExpenses);
        System.out.printf("Remaining Balance     : %.2f \n", totalIncome);
        System.out.println("=========================================");

    }
}
