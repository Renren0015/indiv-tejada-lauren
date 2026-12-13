package com.joysistvi.s15.discussion;


// Chile / Sub Class
// IS-A Relationship
// Tightly Coupled / Tight Coupling
public class Cat extends Animal {


    private String furColor;


    public Cat(String name, int age, String furColor) {
        super(name, age);
        this.furColor = furColor;
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow meow.");
    }

    @Override
    public void eat() {
        super.eat(); // runs the parent's version first
        System.out.println(getName() + " specifically loves cat food.");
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
