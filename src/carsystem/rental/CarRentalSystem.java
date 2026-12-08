package carsystem.rental;

import carsystem.common.RentalSystem;
import carsystem.common.person.Customer;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class CarRentalSystem extends RentalSystem {
    private ArrayList<RentalCar> rentalCars;
    private ArrayList<RentalCarSession> rentalSessions;

    public CarRentalSystem() {
        this.rentalCars = new ArrayList<>();
        this.rentalSessions = new ArrayList<>();
    }

    public void addRental(RentalCar rentalCar) {

        if (rentalCar == null || rentalCar.getVehicle() == null) {
            System.out.println("등록할 차량이 없습니다.");
            return;
        }

        for (RentalCar car : rentalCars) {
            if (car.getId().equals(rentalCar.getId())) {
                System.out.println("Rental car with ID " + rentalCar.getId() + " already exists.");
                return;
            }
        }

        rentalCars.add(rentalCar);
    }

    public boolean removeRental(String id) {
        for (RentalCar car : rentalCars) {
            if (car.getId().equals(id) && car.isAvailable()) {
                rentalCars.remove(car);
                return true;
            }
        }
        return false;
    }

    public void printRentalCars() {
        System.out.println("==================== 렌터카 목록 ====================");
        for (RentalCar car : rentalCars) {
            System.out.println("| " + car.getId() + " | " + (car.isAvailable() ? "✅ 대여 가능 " : "🔴 대여 중   ") + " | 하루 " + String.format("%,7d", car.getDailyRate()) + "원 | " + car.getVehicle().getModel() + " (" + car.getVehicle().getLicensePlate() + ")");
        }
        System.out.println("=====================================================");
    }

    public RentalCar findRentalCar(String rentalId) {
        for (RentalCar car : rentalCars) {
            if (car.getId().equals(rentalId)) {
                return car;
            }
        }
        return null; // 해당 ID의 차량이 없을 경우 null 반환
    }

    public RentalCarSession rentCar(Customer customer, String rentalId, LocalDateTime expectedEnd) {

        // 이미 대여 중인 차량이 있는지 확인 
        if(customer.getRentalCar() != null && customer.getRentalCar().isActive()) {
            System.out.println("Customer " + customer.getName() + "은 이미 대여 중인 차량이 있습니다.");
            return null;
        }

        // 반납 예정 시간 체크 
        if(expectedEnd == null || !expectedEnd.isAfter(LocalDateTime.now())) {
            System.out.println("반납 예정 시간이 올바르지 않습니다.");
            return null;
        }

        RentalCar car = findRentalCar(rentalId);
        if (car != null && car.isAvailable()) {
            RentalCarSession session = new RentalCarSession(LocalDateTime.now(), customer, car, expectedEnd);
            rentalSessions.add(session);
            car.setAvailable(false); // 차량을 대여 중으로 설정
            customer.setRentalCar(session);
            return session;
        }
        return null; // 차량이 없거나 대여 중일 경우 null 반환
    }


    public int returnCar(RentalCarSession session) {

        if (session == null || !rentalSessions.contains(session) || !session.isActive()) {
            System.out.println("유효하지 않은 세션입니다.");
            return -1; // 세션이 유효하지 않거나 존재하지 않을 경우 -1 반환
        }

        if (session.getRentalCar().getVehicle().isParked()) {
            System.out.println("주차되어 있는 차량입니다. 출차 후 반납해 주세요.");
            return -1; // 세션이 유효하지 않거나 존재하지 않을 경우 -1 반환
        }

        if (session != null && session.isActive()) {
            RentalCar car = session.getRentalCar();

            session.endSession(LocalDateTime.now());
            
            car.setAvailable(true); // 차량을 다시 사용 가능 상태로 설정
            session.getCustomer().setRentalCar(null); // 고객의 대여 세션 초기화
            return session.calculateFee(); // 요금 계산 후 반환
        }
        return -1; // 세션이 유효하지 않거나 이미 종료된 경우 -1 반환
    }

    public void printActiveRentals() {
        System.out.println("Active Rental Sessions:");
        for (RentalCarSession session : rentalSessions) {
            if (session.isActive()) {
                System.out.println("Customer: " + session.getCustomer().getName() + ", Car ID: " + session.getRentalCar().getId() + ", Expected End: " + session.getExpectedEnd());
            }
        }
    }
}
