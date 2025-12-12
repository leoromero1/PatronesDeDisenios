package org.example;

import org.example.factories.GalaClothesFactory;
import org.example.factories.SportClothesFactory;
import org.example.products.shirt.GalaShirt;
import org.example.products.shirt.SportShirt;
import org.example.products.shoe.GalaShoe;
import org.example.products.shoe.SportShoe;
import org.example.products.trousers.GalaTrousers;
import org.example.products.trousers.SportTrousers;

public class Main {
    public static void main(String[] args) {
        IClothesFactory sportClothesFactory = new SportClothesFactory();

        SportShirt sportShirt = (SportShirt) sportClothesFactory.createShirt();
        SportShoe sportShoe = (SportShoe) sportClothesFactory.createShoes();
        SportTrousers sportTrousers = (SportTrousers) sportClothesFactory.createTrousers();

        System.out.println("Ejemplo de ropa deportiva");
        sportShirt.hasButtons();
        sportShoe.isRunningShoes();
        sportTrousers.getClosureType();

        IClothesFactory galaClothesFactory = new GalaClothesFactory();

        GalaShirt galaShirt = (GalaShirt) galaClothesFactory.createShirt();
        GalaShoe galaShoe = (GalaShoe) galaClothesFactory.createShoes();
        GalaTrousers galaTrousers = (GalaTrousers) galaClothesFactory.createTrousers();

        System.out.println("\nEjemplo de Ropa de gala");
        galaShirt.hasButtons();
        galaShoe.isRunningShoes();
        galaTrousers.getClosureType();

    }
}
