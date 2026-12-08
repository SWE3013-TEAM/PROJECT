package carsystem.rental;

import carsystem.common.Rentable;
import carsystem.common.vehicle.Vehicle;

public class RentalCar implements Rentable {
    private String rentalId;
    private boolean available;
    private int dailyRate;

    private Vehicle vehicle;

    public RentalCar(String rentalId, int dailyRate, Vehicle vehicle) {
        this.rentalId = rentalId;
        this.dailyRate = dailyRate;
        this.available = true; // Initially, the car is available for rent
        
        this.vehicle = vehicle;
    }

    @Override
    public String getId() {
        return rentalId;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }   

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getDailyRate() {
        return dailyRate;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public boolean setDailyRate(int dailyRate) {
        if (!isAvailable()) return false;
        else {
            this.dailyRate = dailyRate;
            return true;
        }
    }
}
