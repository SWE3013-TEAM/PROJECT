package carsystem;

import carsystem.parking.ParkingSystem;
import carsystem.parking.spot.ChargingSpot;
import carsystem.parking.spot.DisabledSpot;
import carsystem.parking.spot.RegularSpot;
import carsystem.rental.CarRentalSystem;
import carsystem.ui.Runner;

public class Main {

    public static void main(String[] args) {
        ParkingSystem parkingSystem = new ParkingSystem(120, 1000, 500);
        CarRentalSystem carRentalSystem = new CarRentalSystem();

        // TODO: 더미 데이터
        parkingSystem.addParkingSpot(new RegularSpot("F1-1"));
        parkingSystem.addParkingSpot(new RegularSpot("F1-2"));
        parkingSystem.addParkingSpot(new RegularSpot("F1-3"));
        parkingSystem.addParkingSpot(new RegularSpot("F1-4"));
        parkingSystem.addParkingSpot(new RegularSpot("F1-5"));
        parkingSystem.addParkingSpot(new ChargingSpot("F1-6"));
        parkingSystem.addParkingSpot(new ChargingSpot("F1-7"));
        parkingSystem.addParkingSpot(new RegularSpot("F1-8"));
        parkingSystem.addParkingSpot(new RegularSpot("F1-9"));
        parkingSystem.addParkingSpot(new DisabledSpot("F1-10"));
        parkingSystem.addParkingSpot(new DisabledSpot("F1-11"));
        parkingSystem.addParkingSpot(new RegularSpot("F1-12"));

        Runner runner = new Runner();
        while (true) runner.run(parkingSystem, carRentalSystem);
    }
}