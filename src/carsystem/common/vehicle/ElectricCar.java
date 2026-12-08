package carsystem.common.vehicle;

public class ElectricCar extends Car {
    private int battery; // 배터리 용량 (kWh)

    public ElectricCar(String model, String licensePlate, int weight, int height, boolean hadDisabledPermit, int battery) {
        super(model, licensePlate, weight, height, hadDisabledPermit);
        this.battery = battery;
    }

    public int getBattery() {
        return battery;
    }

    public void charge(int amount) {
        if (amount < 0) {
            amount = 0; // 충전량이 음수인 경우 0으로 설정
        }
        battery += amount;

        if(battery > 100) {
            battery = 100; 
        }
    } 
}
