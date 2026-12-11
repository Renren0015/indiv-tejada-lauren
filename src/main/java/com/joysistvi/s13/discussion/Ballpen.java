package com.joysistvi.s13.discussion;

public class Ballpen {

    // Data Hiding
    private String brand;
    private String color;
    private double pointSize;
    private double weightInGrams;


    // (Shortcut)Alt + Insert for Setter, Getter, Constructor, and ETC

    /*Default
    public Ballpen() {  }*/
    public Ballpen() {
        System.out.println("Ballpen constructor");
    }

    // Special Method
    public Ballpen(String brand, String color, double pointSize, double weightInGrams) {

        this.brand = brand;
        this.color = color;
        this.pointSize = pointSize;
        this.weightInGrams = weightInGrams;

    }

    public Ballpen(String brand, String color, double pointSize) {

        this.brand = brand;
        this.color = color;
        this.pointSize = pointSize;

    }

    // Human-Readable String Representation of an Object
    @Override
    public String toString() {
        return "Brand: " + brand + "\n"
                + "Color: " + color + "\n"
                + "PointSize: " + pointSize + "\n"
                + "WeightInGrams: " + weightInGrams;
    }



    // Setter Method for Brand or Mutator Method
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPointSize(Double pointSize) {
        this.pointSize = pointSize;
    }

    public void setWeightInGrams(Double weightInGrams) {
        this.weightInGrams = weightInGrams;
    }

    // Getter or Accessor Method for Brand
    public String getBrand() {
        return brand;
    }

    public String getColor() {
        return color;
    }

    public double getPointSize() {
        return pointSize;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

}
