package org.example.factoryMethod.models;

import org.example.factoryMethod.IVehicle;

public class Truck implements IVehicle {
    @Override
    public void start() {
        System.out.println("Enendiendo el Camión!!");
    }

    @Override
    public void stop() {
        System.out.println("Apagando el Camión!!");
    }

}