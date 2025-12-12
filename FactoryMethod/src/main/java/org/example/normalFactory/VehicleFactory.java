package org.example.normalFactory;

import org.example.normalFactory.models.Car;
import org.example.normalFactory.models.MotorCycle;
import org.example.normalFactory.models.Plane;
import org.example.normalFactory.models.Truck;

public class VehicleFactory {
    public IVehicle createVehicle(String typeOfVehicle) {

        if (typeOfVehicle.equalsIgnoreCase("car")) {
            return new Car();
        }
        if (typeOfVehicle.equalsIgnoreCase("Motorcycle")) {
            return new MotorCycle();
        }
        if (typeOfVehicle.equalsIgnoreCase("Plane")) {
            return new Plane();
        }
        if (typeOfVehicle.equalsIgnoreCase("Truck")) {
            return new Truck();
        }
        return null;
    }
}
