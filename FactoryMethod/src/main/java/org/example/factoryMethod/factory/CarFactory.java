package org.example.factoryMethod.factory;

import org.example.factoryMethod.IVehicle;
import org.example.factoryMethod.models.Car;

public class CarFactory extends VehicleFactory{

    @Override
    public IVehicle createVehicle() {
        return new Car();
    }
}
