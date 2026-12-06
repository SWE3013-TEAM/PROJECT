package carsystem.parking.spot;

public class ChargingSpot extends ParkingSpot {
    private boolean charging; // 전기차 충전 가능 여부

    public ChargingSpot(String id) {
        super(id);
        this.charging = false; // 초기에는 충전 중이 아님
    }

    public boolean isCharging() {
        return charging;
    }

    public void setCharging(boolean charging) {
        this.charging = charging;
    }
}
