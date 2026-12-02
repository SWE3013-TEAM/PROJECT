package carsystem.common.person;

import carsystem.common.vehicle.Vehicle;
import carsystem.parking.ParkingSession;
import carsystem.rental.RentalCarSession;

public class Customer extends Person {
    private String licenseNumber;
    private Vehicle vehicle;
    private ParkingSession parkingSession;
    private RentalCarSession rentalCarSession;

    public Customer(String name, String id, String licenseNumber) {
        super(name, id);
        this.licenseNumber = licenseNumber;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public Vehicle getVehicle() {
        return vehicle; 
    }

    //소유 차량 등록
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }


    //주차 시스템
    public ParkingSession getParking() {
        return parkingSession;
    }

    public void setParking(ParkingSession parkingSession) {
        this.parkingSession = parkingSession;
    }


    //렌트카 시스템
    public RentalCarSession getRentalCar() {
        return rentalCarSession;
    }

    public void setRentalCar(RentalCarSession rentalCarSession) {
        this.rentalCarSession = rentalCarSession;
    }

}
