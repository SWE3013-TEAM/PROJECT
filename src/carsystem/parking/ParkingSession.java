package carsystem.parking;

import carsystem.common.RentalSession;
import carsystem.common.person.Customer;
import carsystem.common.vehicle.Vehicle;
import carsystem.parking.spot.ParkingSpot;
import java.time.LocalDateTime;

// 주차 시작 및 종료 정보를 관리하는 클래스
public class ParkingSession extends RentalSession {
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
    // 주차를 하고 있다면 true, 주차를 끝냈다면 false로 설정
    private boolean active;

    public ParkingSession(Vehicle vehicle, ParkingSpot parkingSpot) {
        super(LocalDateTime.now(), null); // 주차 시작 시점은 현재 시간, 종료 시점은 null로 설정
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.active = true;
    }

    // public ParkingSession(LocalDateTime startTime, LocalDateTime endTime, Vehicle vehicle, ParkingSpot parkingSpot) {
    //     super(startTime, endTime);
    //     this.vehicle = vehicle;
    //     this.parkingSpot = parkingSpot;
    //     this.active = true;
    // }

    public Vehicle getVehicle() {
        return vehicle;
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

    public long getDurationMinutes(){
        if (getEndTime() != null) {
            return java.time.Duration.between(getStartTime(), getEndTime()).toMinutes();
        } else {
            return java.time.Duration.between(getStartTime(), LocalDateTime.now()).toMinutes();
        }
    }

}
