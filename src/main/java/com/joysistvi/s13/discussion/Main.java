package com.joysistvi.s13.discussion;

public class Main {

    public static void main(String[] args) {
        Ballpen ballpen = new Ballpen("HBW", "Red", 1.5, 8.9);
        Ballpen ballpen2 = new Ballpen("HBW", "Red", 1.5);
        Ballpen ballpen3 = new Ballpen();

        System.out.println(ballpen);

        ballpen.setBrand("Panda");
        ballpen.setColor("Green");
        ballpen.setPointSize(2.0);
        ballpen.setWeightInGrams(8.5);

        // Ballpen Info Program
        System.out.println("Brand: " + ballpen.getBrand());
        System.out.println("Color: " + ballpen.getColor());
        System.out.println("Point Size: " + ballpen.getPointSize() + "mm");
        System.out.println("Weight In Grams: " + ballpen.getWeightInGrams() + " grams");
        //test

    }

}
