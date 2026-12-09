package com.joysistvi.s11.discussion;

public class JavaMethod {

    // syntax

    /*
        returnType methodName(parameters) {
            // method body
        }
    */
    public static void main(String[] args) {
        greet("Winter");
        System.out.println(sum(50, 100, 150));
    }

    // Does a task and gives nothing back
    // Method greet will only display something , it gives nothing back
    static void greet(String name) {
        print("Hello, " + name);
    }

    static void print(String wordToPrint) {
        System.out.println(wordToPrint);
    }


    static int sum(int a, int b, int c) {
        return a + b + c;
    }


    /*// syntax

    *//*
        returnType methodName(parameters) {
            // method body
        }
    *//*
    public static void main(String[] args) {
        greet("Winter", 30, true);
    }

    // Method greet will only display something , it gives nothing back
    static void greet(String name, int age, boolean isActive) {
        System.out.println("Hello, " + name);
    }*/


}
