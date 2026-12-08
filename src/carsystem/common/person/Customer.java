package carsystem.common.person;

import carsystem.common.vehicle.Vehicle;
import carsystem.rental.RentalCarSession;

public class Customer extends Person {
    private String licenseNumber;
    private Vehicle vehicle;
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

    //렌트카 시스템
    public RentalCarSession getRentalCar() {
        return rentalCarSession;
    }

    public void setRentalCar(RentalCarSession rentalCarSession) {
        this.rentalCarSession = rentalCarSession;
    }

}
