package com.joysistvi.s14.discussion;

public class Dog extends Animal{

    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public Dog(String name, int ageInMonths) {
        super(name, ageInMonths);
    }

    void swim() {
        System.out.println(getName() + " can swim.");
    }

    @Override
    public String toString() {
        return "Type: Dog\n" +
                super.toString() + "\n" +
                "Breed: " + breed;
    }



}
