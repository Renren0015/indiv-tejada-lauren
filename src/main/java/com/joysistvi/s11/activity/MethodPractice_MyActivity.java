package com.joysistvi.s11.activity;

public class MethodPractice_MyActivity {

    public static void main(String[] args) {

        int width = 30;

        System.out.println("=".repeat(width));
        System.out.println(center("WELCOME TO JAVA", width));
        System.out.println(center("STUDENT INFORMATION SYSTEM", width));
        System.out.println(center("MAIN MENU", width));
        System.out.println("=".repeat(width));
        System.out.println("[1] Add Student");
        System.out.println("[2] View Student");
        System.out.println("[3] Delete Student");
        System.out.println("=".repeat(width));

    }

    static String center(String text, int width) {
        int padding = width - text.length();

        if (padding <= 0) return text;

        return " ".repeat(padding / 2)
                + text;
    }


}
