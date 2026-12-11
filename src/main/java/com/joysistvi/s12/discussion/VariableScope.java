package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class VariableScope {

    // Why use an instance variable?
    // Instance variables are used in OOP to
    // represent the attributes of an object.
    // Each object can store its own unique data.
    String name; // Instance variable
    static int age = 10; // static variable // global variable

    public static void main(String[] args) {
        b(); // direct call


        float grade = 100.0f; // local variable
        // Instantiation Syntax
        // ClassName objectName = new Constructor();

        VariableScope obj = new VariableScope();


        obj.name = "Winter";
        System.out.println(obj.name);


        System.out.println(age);

    }

    static void printAge() {
        float temp = 38.5f; // local variable
        VariableScope obj = new VariableScope();
        obj.name = "Fall";
        System.out.println(obj.name);
        System.out.println(age);
    }

    void blockScope(){
        int year = 2026;
        int myAge = 0;

        if (year == 2026) {
            myAge = 26;
        } else if (year == 2027) {
            myAge = 27;
        }
        System.out.println(myAge);

        for (int i = 0; i < 5; i++) {
            System.out.println(i);
        }
        /*
            Compilation Error
            Runtime Exception
        */
    }

    // Instance method vs. Static method

    String fname;
    void a(){

    } // instance method

    static void b(){

    } // static method

    void c(){
        a();
        System.out.println(fname);
    }

    /*
    static property belongs to the class
    instance property belongs to the instance
    */



}
