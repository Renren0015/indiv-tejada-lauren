package com.joysistvi.s02.activity;

public class DataType_Activity {
    public static void main(String[] args) {

        String studentName = "Lauren L. Tejada";
        char batch = '\u0035';
        byte studentAge = 25;
        short rateJavaScaleSkills = 1;
        int coTrainees = 25;
        long worldPopulation = 99999999999L;
        float moneyBalance = 00.50F;
        double longitude = 121.76654050000002;
        boolean isPoliticianCorrupt = true;

        System.out.println("★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★");
        System.out.println("                 JAVA DATA TYPES ACTIVITY");
        System.out.println("★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★");
        System.out.println("Student Name (String)           : " + studentName);
        System.out.println("Batch (char)                    : " + batch);
        System.out.println("Student Age (byte)              : " + studentAge);
        System.out.println("Java Rate Scale 1-10 (short)    : " + rateJavaScaleSkills);
        System.out.println("Co-Trainees Count (int)         : " + coTrainees);
        System.out.println("World Population (long)         : " + worldPopulation);
        System.out.println("Wallet Balance (float)          : " + "₱" + moneyBalance);
        System.out.println("Longitude (double)              : " + longitude);
        System.out.println("Is Politician Corrupt? (boolean): " + isPoliticianCorrupt);
        System.out.println("★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★");
    }
}
