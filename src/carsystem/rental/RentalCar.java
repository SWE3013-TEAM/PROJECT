package carsystem.rental;

import carsystem.common.Rentable;

public class RentalCar implements Rentable {
    private String rentalId;
    private boolean available;
    private int dailyRate;

    public RentalCar(String rentalId, int dailyRate) {
        this.rentalId = rentalId;
        this.dailyRate = dailyRate;
        this.available = true; // Initially, the car is available for rent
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

}
