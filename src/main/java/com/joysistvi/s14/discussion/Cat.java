package com.joysistvi.s14.discussion;


// Chile / Sub Class
// IS-A Relationship
// Tightly Coupled / Tight Coupling
public class Cat extends Animal {


    private String furColor;


    public Cat(String name, int age, String furColor) {
        super(name, age);
        this.furColor = furColor;
    }

    public void scratch() {
        System.out.println(getName() + " is scratching the sofa.");
    }

    @Override
    public String toString() {
        return "Type: Cat\n" +
                super.toString() + "\n" +
                "Fur Color: " + furColor;
    }


}
