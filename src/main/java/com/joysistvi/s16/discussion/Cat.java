package com.joysistvi.s16.discussion;


// Chile / Sub Class
// IS-A Relationship
// Tightly Coupled / Tight Coupling
public class Cat extends Animal implements Pet{


    private String furColor;


    public Cat(String name, int age, String furColor) {
        super(name, age);
        this.furColor = furColor;
    }



    public void scratch() {
        System.out.println(getName() + " is scratching the sofa.");
    }

    @Override
    public void eat() {
        System.out.println(getName() + " especially loves cat food.");
    }

    @Override
    public void play() {
        System.out.println(getName() + " chases a ball of yarn for " +
                MAX_PLAY_MINUTES + " minutes.");
    }

    @Override
    public void showAffection() {
        System.out.println(getName() + " purrs and rubs against you.");
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow meow!");
    }


    public void move() {
        System.out.println(getName() + " cat is moving");
    }

    @Override
    public String toString() {
        return "Type: Cat\n" +
                super.toString() + "\n" +
                "Fur Color: " + furColor;
    }



}
