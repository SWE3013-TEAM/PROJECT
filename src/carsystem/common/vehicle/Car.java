package carsystem.common.vehicle;

public class Car extends Vehicle {
    //일반 차량으로 생성자만 작성.

    public Car(String model, String licensePlate, int weight, int height, boolean hadDisabledPermit) {
        super(model, licensePlate, weight, height, hadDisabledPermit);
    }
    
}
