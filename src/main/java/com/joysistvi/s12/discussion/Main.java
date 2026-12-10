package com.joysistvi.s12.discussion;

public class Main {

    public static void main(String[] args) {

        Laptop laptop = new Laptop(); // Instantiating an object of Laptop class
        laptop.brand = "Dell";
        laptop.color = "Black";
        laptop.cpu = "ryzen5600g";
        laptop.ramInGb = 16;
        laptop.weightInKg = 1.5f;

        laptop.browse();
        laptop.editVideo();
        laptop.watchMovie();
        laptop.playGames();
        laptop.storeFiles();

        Laptop laptop2 = new Laptop();
        laptop2.brand = "Samsung";
        laptop2.color = "Red";
        laptop2.cpu = "ryzen5700g";
        laptop2.ramInGb = 8;
        laptop2.weightInKg = 1.2f;

        laptop2.editVideo();
        laptop2.playGames();
        laptop2.storeFiles();

        Laptop laptop3 = new Laptop();
        laptop3.brand = "Sony";
        laptop3.color = "Blue";
        laptop3.cpu = "ryzen2200g";
        laptop3.ramInGb = 12;
        laptop3.weightInKg = 1.4f;

        laptop3.editVideo();
        laptop3.browse();





    }



}
