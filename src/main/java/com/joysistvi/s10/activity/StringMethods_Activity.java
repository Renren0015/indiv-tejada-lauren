package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {


        String text = "CodeGo Java Programming";


        // contains() Java checks if yung specific word na gusto mong ipacheck is nag i-exist
        System.out.println("contains(): " +
                text.contains("Java"));

        // endsWith() Java checks if yung last word na gusto mong i-check is nag-sisimula
        // sa exact word na pinacheck mo
        System.out.println("endsWith(): " +
                text.endsWith("Programming"));

        // startsWith() Java checks if yung first word na pina-chieck mo is nag-sisimula
        // sa exact word na ipapacheck mo
        System.out.println("startsWith(): " +
                text.startsWith("CodeGo"));

        // indexOf() Java checks kung saan index nagsisimula ang specific word na inilagay mo
        // 0 1 2 3 4 5   6    7 8 9 10  11   12 13 14 15 16 17 18 19 20 21 22
        // C o d e G o (space)J a v a (space)P  r  o  g  r  a  m  m  i  n  g
        System.out.println("indexOf(): " +
                text.indexOf("Java"));

        // trim() trim yung excess space sa simula ng string and sa dulo ng string
        String name = "         CodeGo Java Programming        ";
        System.out.println("trim(): " + name.trim());

        // replace() nirireplace niya yung specific text sa string mo
        // then mapipilitan mo yun if tama yung input mo
        System.out.println("replace(): " +
                text.replace("Java", "C++"));

        // toCharArray() kinoconvert lang neto yung string into an array of characters
        char[] letters = "CodeGo".toCharArray();
        System.out.println("toCharArray(): " +
                Arrays.toString(letters));

        // valueOf() pwede mo i-print yung double/float/int numbers into a string
        int number = 42;
        String result = String.valueOf(number);
        System.out.println("valueOf(): " + result);


        /*
        contains(): true
        endsWith(): true
        startsWith(): true
        indexOf(): 7
        trim(): CodeGo Java Programming
        replace(): CodeGo C++ Programming
        toCharArray(): [C, o, d, e, G, o]
        valueOf(): 42
        */
    }

}
