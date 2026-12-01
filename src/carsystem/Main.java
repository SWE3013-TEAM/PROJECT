package carsystem;

import carsystem.parking.ParkingSystem;
import carsystem.rental.CarRentalSystem;
import carsystem.ui.Runner;

public class Main {

    public static void main(String[] args) {
        ParkingSystem parkingSystem = new ParkingSystem();
        CarRentalSystem carRentalSystem = new CarRentalSystem();

        while (true) new Runner().run(parkingSystem, carRentalSystem);
    }
}
