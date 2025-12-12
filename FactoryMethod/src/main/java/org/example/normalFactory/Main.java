package org.example.normalFactory;

import org.example.normalFactory.models.Plane;

public class Main {
    public static void main(String[] args) {
        Plane avion = new Plane();
        VehicleFactory vehicleFactory = new VehicleFactory();

        IVehicle car = vehicleFactory.createVehicle(TypeOfVehicle.CAR.name());
        IVehicle moto = vehicleFactory.createVehicle(TypeOfVehicle.MOTORCYCLE.name());
        IVehicle truck = vehicleFactory.createVehicle(TypeOfVehicle.TRUCK.name());
        IVehicle plane = vehicleFactory.createVehicle(TypeOfVehicle.PLANE.name());

        car.start();
        moto.start();
        truck.start();
        plane.start();
        avion.fly();
        car.stop();
        moto.stop();
        truck.stop();
        plane.stop();
    }
}
