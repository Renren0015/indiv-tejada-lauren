package com.joysistvi.s04.activity;

public class Operator_Activity {

    public static void main(String[] args) {

        int age = 20;
        boolean hasValidID = age > 18 && age >= 18;
        String allowed = hasValidID ? "Allowed to enter event" : "Not allowed to enter event";

        boolean isWeekend;
        boolean isHoliday;

        int score;

        int num;
        int num2;

        System.out.println("==================================================");
        System.out.println("        JAVA OPERATORS ACTIVITY DASHBOARD         ");
        System.out.println("==================================================");
        System.out.println("[1] EVENT ACCESS CHECK (Logical AND &&)");
        System.out.println("    Age              : " + age);
        System.out.println("    Has Valid ID     : " + hasValidID );
        System.out.println("    Access Status    : " + allowed);
        System.out.println("[2] CLASS SCHEDULE CHECK (Logical OR ||)");
        System.out.println("    Is Weekend       : false");
        System.out.println("    Is Holiday       : true");
        System.out.println("    Class Status     : No classes today");
        System.out.println("[3] EXAM EVALUATION (Ternary Operator ? :)");
        System.out.println("    Student Score    : 82");
        System.out.println("    Final Remark     : Passed");
        System.out.println("[4] NUMBER COMPARISON (Ternary Operator ? :)");
        System.out.println("    First Number     : 45");
        System.out.println("    Second Number    : 78");
        System.out.println("    Larger Number    : 78");
        System.out.println("==================================================");

    }
}
