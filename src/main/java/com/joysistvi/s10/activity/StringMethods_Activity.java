package com.joysistvi.s10.activity;

public class StringMethods_Activity {

    public static void main(String[] args) {

        String containsMessage = "\"CodeGo Java Programming\".contains(\"Java\")";
        System.out.println(containsMessage.contains("Java"));

        String endsWithMessage = "\"CodeGo Java Programming\".endsWith(\"Programming\")";
        System.out.println(endsWithMessage.endsWith("Programming"));

        String startsWithMessage = "\"CodeGo Java Programming\".startsWith(\"CodeGo\")";
        System.out.println(startsWithMessage.startsWith("CodeGo"));


        /*contains(): true
        endsWith(): true
        startsWith(): true
        indexOf(): 7
        trim(): CodeGo Java Programming
        replace(): CodeGo C++ Programming
        toCharArray(): [C, o, d, e, G, o]
        valueOf(): 42
    }*/
    }
}
