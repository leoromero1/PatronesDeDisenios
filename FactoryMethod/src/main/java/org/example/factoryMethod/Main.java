package org.example.factoryMethod;

import org.example.factoryMethod.factory.CarFactory;
import org.example.factoryMethod.factory.MotorcycleFactory;
import org.example.factoryMethod.factory.PlaneFactory;
import org.example.factoryMethod.factory.TruckFactory;
import org.example.factoryMethod.models.MotorCycle;

public class Main {
    public static void main(String[] args) {
        IVehicle car = new CarFactory().createVehicle();
        IVehicle avion = new PlaneFactory().createVehicle();
        IVehicle camion = new TruckFactory().createVehicle();
        IVehicle moto = new MotorcycleFactory().createVehicle();


        car.start();
        avion.start();
        camion.start();
        moto.start();

        avion.stop();
        car.stop();
        moto.stop();
        camion.stop();


    }
}
