package carsystem.parking;

import carsystem.common.RentalSystem;
import carsystem.common.person.Admin;
import carsystem.common.person.Customer;
import carsystem.common.person.Person;
import carsystem.parking.spot.ChargingSpot;
import carsystem.parking.spot.ParkingSpot;
import carsystem.parking.spot.RegularSpot;

import java.util.ArrayList;

public class ParkingSystem extends RentalSystem {
    private ArrayList<ParkingSpot> spots;
    private ArrayList<ParkingSession> sessions;

    private int baseMinutes;
    private int baseFee;
    private int extraFeePerHour;

    public ParkingSystem(int baseMinutes, int baseFee, int extraFeePerHour) {
        this.spots = new ArrayList<>();
        this.sessions = new ArrayList<>();
        this.baseMinutes = baseMinutes;
        this.baseFee = baseFee;
        this.extraFeePerHour = extraFeePerHour;
    }


    // 주차 공간 추가
    public void addParkingSpot(ParkingSpot spot) {
        spots.add(spot);
    }

    // 주차 Map 출력
    public void printMap() {
        System.out.println("=      ===================================================");
        int i = 0;
        while (i < spots.size()) {
            System.out.print(i == 0 ? "| 입구 " : "|      ");
            int j = 0;
            for (; j < 10 && (i + j) < spots.size(); j++) System.out.print(spots.get(i + j).isAvailable() ? (spots.get(i + j) instanceof RegularSpot ? "| ✅ " : spots.get(i + j) instanceof ChargingSpot ? "| 🔋 " : "| ♿️ ") : "| 🔴 ");
            for (int k = 0; j + k < 10; k++) System.out.print("|    ");
            System.out.println("| (" + spots.get(i).getId() + " ~ " + spots.get(i + j - 1).getId() + ")");
            i += 10;
            
            if (i % 20 == 10) System.out.println("|                                                        |");
        }
        System.out.println("==========================================================");

        int cnt = 0;
        for (ParkingSpot spot : spots) if (spot.isAvailable()) cnt++;
        System.out.println("| 전체 자리: " + spots.size() + " | 주차됨: " + (spots.size() - cnt) + " | 잔여: " + cnt + " |");
    }

    // 주차 여부 확인
    public boolean isParked(Customer customer) {
        for (ParkingSession session : sessions) {
            // 입력받은 차량과 세션의 고객 차량이 동일하고, 세션이 활성화 상태라면 주차 중으로 간주
            if (session.getCustomer().equals(customer) && session.isActive()) {
                return true;
            }
        }
        return false;
    }

    // 주차 시작
    public ParkingSession parking(Customer customer, String spotId) {
        for (ParkingSpot spot : spots) {
            if (spot.getId().equals(spotId) && spot.isAvailable() && spot.canPark(customer.getVehicle())) {
                ParkingSession session = new ParkingSession(customer, spot);
                sessions.add(session);
                spot.setAvailable(false);
                return session;
            }
        }
        return null; // 주차 실패
    }

    public int exitFee(ParkingSession session) {
        if (session != null) {
            long durationMinutes = session.getDurationMinutes();
            if (durationMinutes <= baseMinutes) {
                // 기본 요금 적용
                return baseFee;
            } else {
                // 기본 요금 + 추가 요금 적용
                long extraHours = (durationMinutes - baseMinutes + 59) / 60; // 올림 처리
                return baseFee + (int)(extraHours * extraFeePerHour);
            }
        }
        return 0; // 세션이 유효하지 않은 경우
    }

    // 주차 종료
    public void exitParking(ParkingSession session) {
        if (session != null && session.isActive()) {
            // 주차 종료 시점 기록 + 주차 공간 사용 가능 상태로 변경 + 세션 비활성화
            session.setEndTime(java.time.LocalDateTime.now());
            session.getParkingSpot().setAvailable(true);
            session.setActive(false);

            // 요금 계산 및 출력
            int fee = exitFee(session);
            System.out.println("주차 종료. 요금: " + fee + "원");
        } else {
            System.out.println("유효하지 않은 세션입니다.");
        }
    }


    // 요금 정책 설정 (관리자 권한 필요)
    public void setFeePolicy(Person person, int baseMinutes, int baseFee, int extraFeePerHour) {
        // person이 Admin 인스턴스인지 확인하여 권한 체크
        if (person instanceof Admin) {
            this.baseMinutes = baseMinutes;
            this.baseFee = baseFee;
            this.extraFeePerHour = extraFeePerHour;
        } else {
            System.out.println("권한이 없습니다. 관리자만 요금 정책을 설정할 수 있습니다.");
        }
    }

}
