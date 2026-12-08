package carsystem.common.vehicle;

public class Truck extends Vehicle {
    private int load; // 적재량 (kg)

    public Truck(String model, String licensePlate, int weight, int height, boolean hadDisabledPermit, int load) {
        super(model, licensePlate, weight, height, hadDisabledPermit);

        if (load < 0) {
            load = 0; // 적재량이 음수인 경우 0으로 설정
        }
        this.load = load;
    }

    public int getLoad() {
        return load;
    }

    public void setLoad(int load) {
        if (load < 0) {
            load = 0; // 적재량이 음수인 경우 0으로 설정
        }
        this.load = load;
    }
}
