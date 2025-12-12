package org.example.factoryMethod.models;

import org.example.factoryMethod.IVehicle;

public class MotorCycle implements IVehicle {


    @Override
    public void start() {
        System.out.println("Arrancando la MOTO!!");
    }

    @Override
    public void stop() {
        System.out.println("Apagando MOTO!!");

    }
}
