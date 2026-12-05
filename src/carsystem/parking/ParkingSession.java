package carsystem.parking;

import carsystem.common.RentalSession;
import carsystem.common.person.Customer;
import carsystem.parking.spot.ParkingSpot;
import java.time.LocalDateTime;

// 주차 시작 및 종료 정보를 관리하는 클래스
public class ParkingSession extends RentalSession {
    private Customer customer;
    private ParkingSpot parkingSpot;
    private boolean active;

    public ParkingSession(LocalDateTime startTime, LocalDateTime endTime, Customer customer, ParkingSpot parkingSpot) {
        super(startTime, endTime);
        this.customer = customer;
        this.parkingSpot = parkingSpot;
        this.active = true;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

}
