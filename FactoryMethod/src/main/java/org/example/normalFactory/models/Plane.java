package org.example.normalFactory.models;

import org.example.normalFactory.IVehicle;

public class Plane implements IVehicle {
    @Override
    public void start() {
        System.out.println("Despegando el Avión!!");
    }

    @Override
    public void stop() {
        System.out.println("Aterrizando el avion");
    }

    public void fly(){
        System.out.println("Estamos volando");
    }
}