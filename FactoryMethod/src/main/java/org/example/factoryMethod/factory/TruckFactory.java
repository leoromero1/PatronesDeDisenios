package org.example.factoryMethod.factory;

import org.example.factoryMethod.IVehicle;
import org.example.factoryMethod.models.Truck;

public class TruckFactory extends VehicleFactory{
    @Override
    public IVehicle createVehicle() {
        return new Truck();
    }
}
