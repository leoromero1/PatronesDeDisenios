package org.example.factoryMethod.factory;

import org.example.factoryMethod.IVehicle;
import org.example.factoryMethod.models.Plane;

public class PlaneFactory extends VehicleFactory{
    @Override
    public IVehicle createVehicle() {
        return new Plane();
    }
}
