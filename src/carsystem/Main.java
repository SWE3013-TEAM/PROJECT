package carsystem;

import carsystem.common.vehicle.Car;
import carsystem.common.vehicle.ElectricCar;
import carsystem.common.vehicle.Motorcycle;
import carsystem.common.vehicle.Truck;
import carsystem.parking.ParkingSystem;
import carsystem.parking.spot.ChargingSpot;
import carsystem.parking.spot.DisabledSpot;
import carsystem.parking.spot.RegularSpot;
import carsystem.rental.CarRentalSystem;
import carsystem.rental.RentalCar;
import carsystem.ui.Runner;

public class Main {

    public static void main(String[] args) {
        ParkingSystem parkingSystem = new ParkingSystem(120, 1000, 500);
        CarRentalSystem carRentalSystem = new CarRentalSystem();

        // TODO: 더미 데이터
        parkingSystem.addParkingSpot(new RegularSpot("A1"));
        parkingSystem.addParkingSpot(new RegularSpot("A2"));
        parkingSystem.addParkingSpot(new RegularSpot("A3"));
        parkingSystem.addParkingSpot(new RegularSpot("A4"));
        parkingSystem.addParkingSpot(new RegularSpot("A5"));
        parkingSystem.addParkingSpot(new ChargingSpot("A6"));
        parkingSystem.addParkingSpot(new ChargingSpot("A7"));
        parkingSystem.addParkingSpot(new RegularSpot("A8"));
        parkingSystem.addParkingSpot(new RegularSpot("A9"));
        parkingSystem.addParkingSpot(new DisabledSpot("A10"));
        parkingSystem.addParkingSpot(new DisabledSpot("B1"));
        parkingSystem.addParkingSpot(new RegularSpot("B2"));

        // TODO: 더미 데이터
        carRentalSystem.addRental(new RentalCar("001", 60000, new Car("아반떼", "11하1001", 1300, 143, false)));
        carRentalSystem.addRental(new RentalCar("002", 80000, new Car("쏘나타", "11하1002", 1500, 145, false)));
        carRentalSystem.addRental(new RentalCar("003", 90000, new ElectricCar("아이오닉5", "11하1003", 1950, 161, false, 100)));
        carRentalSystem.addRental(new RentalCar("004", 70000, new Car("레이", "11하1004", 1000, 170, true)));
        carRentalSystem.addRental(new RentalCar("005", 100000, new Truck("포터2", "11하1005", 1800, 197, false, 1000)));
        carRentalSystem.addRental(new RentalCar("006", 30000, new Motorcycle("PCX", "11하1006", 130, 110, false)));

        Runner runner = new Runner();
        while (true) runner.run(parkingSystem, carRentalSystem);
    }
}