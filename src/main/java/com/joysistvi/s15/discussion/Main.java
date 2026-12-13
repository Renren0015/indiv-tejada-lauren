package com.joysistvi.s15.discussion;

public class Main {

    public static void main(String[] args) {

        // Left side CAN, right side RUNS.
        /*Animal cat = new Cat("Speed", 20, "white");
        Animal dog = new Dog("Browny", 25, "Super Dog");*/
        Animal animal = new Animal("Generic Animal", 3);
        Cat cat = new Cat("Speed", 20, "white");
        Dog dog = new Dog("Browny", 25, "Super Dog");

        System.out.println("--- makeSound() ---");
        animal.makeSound();
        dog.makeSound();
        cat.makeSound();

        System.out.println("\n--- eat() ---");
        animal.eat();
        dog.eat();
        cat.eat();


    }


}

// Inheritance -> Polymorphism(Method Overriding) -> Abstraction(Abstract Class/Interface)