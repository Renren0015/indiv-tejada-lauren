package com.joysistvi.s14.discussion;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        //Animal animal = new Animal();
        Cat cat = new Cat("Speed", 20, "white");
        Dog dog = new Dog("Browny", 25, "Super Dog");

        System.out.println("=== Cat ===");
        System.out.println(cat);
        cat.eat(); // INHERITED
        cat.makeSound(); // INHERITED
        cat.scratch(); // Cat's Own Method

        System.out.println("\n=== Dog ===");
        System.out.println(dog);
        dog.eat(); // INHERITED
        dog.makeSound(); // INHERITED
        dog.swim(); // Dog's Own Method

    }


}

// Inheritance -> Polymorphism(Method Overriding) -> Abstraction(Abstract Class/Interface)