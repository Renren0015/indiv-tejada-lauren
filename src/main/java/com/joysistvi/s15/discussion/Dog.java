package com.joysistvi.s15.discussion;

public class Dog extends Animal {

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

    // OVERRIDING: same name, same parameters, new body.
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Woof woof!");
    }

    @Override
    public void eat() {
        super.eat(); // runs the parent's version first
        System.out.println(getName() + " specifically loves cat food.");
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
