package carsystem.common.vehicle;

import carsystem.common.person.Customer;
import carsystem.parking.ParkingSession;

public abstract class Vehicle {
    private String model;
    private String licensePlate;
    private int weight;
    private int height;
    private boolean hadDisabledPermit;
    private Customer owner;

    ParkingSession parkingSession = null;

    public Vehicle(String model, String licensePlate, int weight, int height, boolean hadDisabledPermit) {
        // 오버로딩된 생성자를 호출하여 owner를 null로 설정
        this(model, licensePlate, weight, height, hadDisabledPermit, null);
    }

    public Vehicle(String model, String licensePlate, int weight, int height, boolean hadDisabledPermit, Customer owner) {
        this.model = model;
        this.licensePlate = licensePlate;
        this.weight = weight;
        this.height = height;
        this.hadDisabledPermit = hadDisabledPermit;
        this.owner = owner;
    }

    public String getModel() {
        return model;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public int getWeight() {
        return weight;
    }

    public int getHeight() {
        return height;
    }

    public boolean hasDisabledPermit() {
        return hadDisabledPermit;
    }

    public Customer getOwner() {
        return owner;
    }

    public void setOwner(Customer owner) {
        this.owner = owner;
    }

    public boolean isParked() {
        return parkingSession != null && parkingSession.isActive();
    }

    public void setParkingSession(ParkingSession parkingSession) {
        if (parkingSession == null || parkingSession.getVehicle() != this || isParked()) return;
        this.parkingSession = parkingSession;
    }
    public ParkingSession getParkingSession() {
        return parkingSession;
    }
}
