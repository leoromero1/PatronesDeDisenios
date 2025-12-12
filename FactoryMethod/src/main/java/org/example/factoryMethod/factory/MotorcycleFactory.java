package org.example.factoryMethod.factory;

import org.example.factoryMethod.IVehicle;
import org.example.factoryMethod.models.MotorCycle;

public class MotorcycleFactory extends VehicleFactory{
    @Override
    public IVehicle createVehicle() {
        return new MotorCycle();
    }
}
