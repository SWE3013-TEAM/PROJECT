package carsystem.rental;

import carsystem.common.RentalSession;
import carsystem.common.person.Customer;
import java.time.LocalDateTime;

public class RentalCarSession extends RentalSession {
    private Customer customer;
    private RentalCar rentalCar;
    private LocalDateTime expectedEnd;  // 예상 종료 시간
    private boolean active; // 대여 진행 여부

    public RentalCarSession(LocalDateTime startTime, Customer customer, RentalCar rentalCar, LocalDateTime expectedEnd) {
        super(startTime, null); // endTime은 아직 설정되지 않았으므로 null로 초기화

        this.customer = customer;
        this.rentalCar = rentalCar;
        this.expectedEnd = expectedEnd;
        this.active = true; // 대여가 시작되면 active를 true로 설정
    }

    public RentalCarSession(LocalDateTime startTime, LocalDateTime endTime, Customer customer, RentalCar rentalCar, LocalDateTime expectedEnd) {
        super(startTime, endTime);

        this.customer = customer;
        this.rentalCar = rentalCar;
        this.expectedEnd = expectedEnd;
        this.active = true; // 대여가 시작되면 active를 true로 설정
    }

    public Customer getCustomer() {
        return customer;
    }

    public RentalCar getRentalCar() {
        return rentalCar;
    }

    public LocalDateTime getExpectedEnd() {
        return expectedEnd;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setEndTime(LocalDateTime endTime) {
        super.setEndTime(endTime);
    }

    // 연체 여부를 확인하는 메서드
    public boolean isOverdue() {
        if (getEndTime() != null) {
            return getEndTime().isAfter(expectedEnd);
        }

        return active && LocalDateTime.now().isAfter(expectedEnd);
    }

    @Override 
    public int calculateFee(){
        if (getEndTime() == null) {
            System.out.println("아직 반납되지 않은 차량입니다.");
            return 0;
        }

        // 실제 대여 기간 계산 (일 단위, 올림 처리)
        long rentalSeconds = java.time.Duration.between(getStartTime(), getEndTime()).getSeconds();
        long rentalDays = Math.max(1, (rentalSeconds + 86399) / 86400);

        // 기본 대여 요금
        int dailyRate = rentalCar.getDailyRate();
        long baseFee = dailyRate * rentalDays;

        // 연체 기간 계산 (일 단위, 올림 처리)
        long overdueDays = 0;

        if (getEndTime().isAfter(expectedEnd)) {
            long overdueSeconds = java.time.Duration.between(expectedEnd, getEndTime()).getSeconds();
            overdueDays = (overdueSeconds + 86399) / 86400;
        }

        // 연체 시 하루당 기본 요금의 10% 추가
        long overdueFee = Math.round(dailyRate * 0.1 * overdueDays);

        return Math.toIntExact(baseFee + overdueFee);
    }

    public void endSession(LocalDateTime endTime) {
        setEndTime(endTime);
        setActive(false);
        rentalCar.setAvailable(true); // 차량을 다시 사용 가능 상태로 변경
    }

}
