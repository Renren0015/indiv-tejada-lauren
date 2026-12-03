package com.joysistvi.s04.activity;

public class Operator_Activity {

    public static void main(String[] args) {

        int age = 20;
        boolean hasValidID = true;
        String hasAccess = age >= 18 && hasValidID ? "Allowed to enter event" : "Not allowed to enter event";

        boolean isWeekend = false, isHoliday = true;
        String classStatus = isWeekend || isHoliday ? "No classes today" : "Classes today";


        int score = 82;
        String finalRemark = score >= 75 ? "Passed" : "Failed";

        int num = 45, num2 = 78, largeNumber = num > num2 ? num : num2;


        System.out.println("==================================================");
        System.out.println("        JAVA OPERATORS ACTIVITY DASHBOARD         ");
        System.out.println("==================================================" + "\n");
        System.out.println("[1] EVENT ACCESS CHECK (Logical AND &&)");
        System.out.println("    Age              : " + age);
        System.out.println("    Has Valid ID     : " + hasValidID );
        System.out.println("    Access Status    : " + hasAccess + "\n");
        System.out.println("[2] CLASS SCHEDULE CHECK (Logical OR ||)");
        System.out.println("    Is Weekend       : " + isWeekend);
        System.out.println("    Is Holiday       : " + isHoliday);
        System.out.println("    Class Status     : " + classStatus + "\n");
        System.out.println("[3] EXAM EVALUATION (Ternary Operator ? :)");
        System.out.println("    Student Score    : " + score);
        System.out.println("    Final Remark     : " + finalRemark + "\n");
        System.out.println("[4] NUMBER COMPARISON (Ternary Operator ? :)" );
        System.out.println("    First Number     : " + num);
        System.out.println("    Second Number    : " + num2);
        System.out.println("    Larger Number    : " + largeNumber + "\n");
        System.out.println("==================================================");

    }
}
