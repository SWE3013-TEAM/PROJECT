package carsystem.parking.spot;

import carsystem.common.Rentable;
import carsystem.common.vehicle.Vehicle;

public abstract class ParkingSpot implements Rentable {
    private String id; // 주차 공간 고유 ID(식별자)
    private boolean available;

    public ParkingSpot(String id) {
        this.id = id;
        this.available = true; // 주차 공간은 기본적으로 사용 가능 상태로 초기화
    }

    @Override 
    public String getId() {
        return id;
    }

    @Override 
    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract boolean canPark(Vehicle vehicle);
}
