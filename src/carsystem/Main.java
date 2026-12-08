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

        // 더미 데이터 : 주차 공간
        parkingSystem.addParkingSpot(new DisabledSpot("A1"));
        parkingSystem.addParkingSpot(new DisabledSpot("A2"));
        for (int i = 3; i <= 10; i++) parkingSystem.addParkingSpot(new RegularSpot("A" + i));
        for (int i = 1; i <= 6; i++) parkingSystem.addParkingSpot(new RegularSpot("B" + i));
        for (int i = 7; i <= 10; i++) parkingSystem.addParkingSpot(new ChargingSpot("B" + i));

        // 더미 데이터 : 렌터카
        carRentalSystem.addRental(new RentalCar("001", 45000, new Car("캐스퍼", "152하3084", 1040, 158, false)));
        carRentalSystem.addRental(new RentalCar("002", 60000, new Car("아반떼 CN7", "168하5217", 1280, 142, false)));
        carRentalSystem.addRental(new RentalCar("003", 80000, new Car("쏘나타 DN8", "137허2946", 1480, 145, false)));
        carRentalSystem.addRental(new RentalCar("004", 120000, new Car("그랜저 GN7", "191호7352", 1650, 146, false)));
        carRentalSystem.addRental(new RentalCar("005", 130000, new Car("카니발", "174하8063", 2100, 178, false)));
        carRentalSystem.addRental(new RentalCar("006", 95000, new ElectricCar("아이오닉5", "183허4471", 1950, 161, false, 84)));
        carRentalSystem.addRental(new RentalCar("007", 100000, new ElectricCar("EV6", "126호9185", 1930, 155, false, 84)));
        carRentalSystem.addRental(new RentalCar("008", 70000, new Car("레이 휠체어슬로프", "145하6628", 1100, 170, true)));
        carRentalSystem.addRental(new RentalCar("009", 90000, new Truck("포터2", "89하1739", 1800, 197, false, 1000)));
        carRentalSystem.addRental(new RentalCar("010", 30000, new Motorcycle("PCX 125", "서울강남가4821", 133, 111, false)));

        Runner runner = new Runner();
        while (true) runner.run(parkingSystem, carRentalSystem);
    }
}