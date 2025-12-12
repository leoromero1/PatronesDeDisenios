package org.example.normalFactory.models;

import org.example.normalFactory.IVehicle;

public class Car implements IVehicle {
    @Override
    public void start() {
        System.out.println("Arrancando el auto!!");
    }

    @Override
    public void stop() {
        System.out.println("Apagando el auto!!");
    }
}
