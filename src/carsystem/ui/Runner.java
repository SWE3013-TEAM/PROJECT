package carsystem.ui;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import carsystem.common.person.Admin;
import carsystem.common.person.Customer;
import carsystem.common.person.Person;
import carsystem.common.vehicle.Car;
import carsystem.common.vehicle.ElectricCar;
import carsystem.common.vehicle.Motorcycle;
import carsystem.common.vehicle.Truck;
import carsystem.common.vehicle.Vehicle;
import carsystem.parking.ParkingSession;
import carsystem.parking.ParkingSystem;
import carsystem.rental.CarRentalSystem;
import carsystem.rental.RentalCar;
import carsystem.rental.RentalCarSession;

public class Runner {

    private Scanner scan = new Scanner(System.in);
    private Map<String, Person> userMap = new HashMap<>();

    // ============

    public Person login() {
        System.out.println("┌────────────────────┐");
        System.out.println("│       로그인       │");
        System.out.println("└────────────────────┘");
        System.out.println("* 관리자 계정은 'admin'으로 로그인할 수 있습니다.");
        System.out.println();

        String name;
        while (true) {
            System.out.print("이름: ");
            name = scan.nextLine();

            if (name.equals("admin")) {
                System.out.print("정말 관리자 계정으로 로그인 하시겠습니까? (Y or N): ");
                if (scan.nextLine().toUpperCase().equals("Y")) {
                    if (!userMap.containsKey(name)) userMap.put(name, new Admin(name, name));
                    return userMap.get(name);
                }
            }
            else {
                if (userMap.containsKey(name)) {
                    System.out.println("기존 계정을 불러왔습니다.");
                    return userMap.get(name);
                }
                break;
            }
        }

        System.out.print("운전면허 번호: ");
        String licenseNumber = scan.nextLine();

        Customer user = new Customer(name, name, licenseNumber);

        System.out.print("차량이 있나요? (Y or N): ");
        if (scan.nextLine().toUpperCase().equals("Y")) {
            user.setVehicle(inputVehicle());
        }

        userMap.put(name, user);
        return user;
    }

    public void welcome(Person person) {
        String name = person.getName();

        System.out.println();
        System.out.println("*************************");
        System.out.println(" 안녕하세요. " + name + "님.");
        System.out.println("*************************");
        System.out.println();
    }

    // ============

    public enum Menu {
        EXIT,
        MY_INFO,
        ADMIN_PAGE,
        PARKING_LOT,
        RENTAL_CAR,
    }
    
    public Menu selectMenu() {
        System.out.println("┌───┬────────────────────┬───┬────────────────────┐┌───┬────────────────────┐");
        System.out.println("│ 1 │ 내 정보            │ 3 │ 주차장             ││ 0 │ 로그아웃           │");
        System.out.println("├───┼────────────────────┼───┼────────────────────┤└───┴────────────────────┘");
        System.out.println("│ 2 │ 관리자 페이지      │ 4 │ 렌터카             │");
        System.out.println("└───┴────────────────────┴───┴────────────────────┘");

        while (true) {
            System.out.println();
            System.out.print("메뉴 선택: ");

            try {
                int select = scan.nextInt(); scan.nextLine();

                if (select < 0 || Menu.values().length <= select) {
                    System.out.println("메뉴가 존재하지 않습니다. 다시 입력해주세요.");
                    continue;
                }
                
                return Menu.values()[select];
            }
            catch (Exception e) {
                System.out.println("알 수 없는 오류가 발생했습니다. 다시 입력해주세요. (오류: " + e + ")");
                scan.nextLine();
            }
        }
    }

    // ============

    public void myInfo(Person person) {
        System.out.print("이름: " + person.getName());
        if (person instanceof Admin) System.out.println(" (관리자)");
        else {
            Customer customer = (Customer) person;
            Vehicle vehicle = customer.getVehicle();
            boolean parked = vehicle != null && vehicle.isParked();

            System.out.println();
            System.out.println("면허 번호: " + customer.getLicenseNumber());

            if (customer.getVehicle() != null) {
                System.out.print("차량: " + customer.getVehicle().getModel() + " (" + customer.getVehicle().getLicensePlate() + ")");
                if (parked) System.out.println(" -> 주차 중 (" + vehicle.getParkingSession().getParkingSpot().getId() + ")");
                else System.out.println();
            }
            else System.out.println("차량 없음");

            if (customer.getRentalCar() != null) System.out.println("렌트 중: " + customer.getRentalCar().getRentalCar().getId());

            System.out.println();
            System.out.println("┌───┬────────────────────┬───┬────────────────────┐");
            System.out.println("│ 1 │ 새 차량 등록        │ 2 │ 차량 삭제        │");
            System.out.println("└───┴────────────────────┴───┴────────────────────┘");

            int menu = -1;
            while (menu == -1) {
                try { menu = scan.nextInt(); scan.nextLine(); }
                catch (Exception e) { scan.nextLine(); }
            }

            if (menu == 1) {
                if (parked) System.out.println("차량이 주차되어 있습니다. 출차가 필요합니다.");
                else customer.setVehicle(inputVehicle());
            }
            else if (menu == 2) {
                if (parked) System.out.println("차량이 주차되어 있습니다. 출차가 필요합니다.");
                else customer.setVehicle(null);
            }
        }
    }

    public Vehicle inputVehicle() {
        Vehicle vehicle = null;
        while (vehicle == null) {
            System.out.println("* 승용차: 1, 전기차: 2, 오토바이: 3, 트럭: 4");
            System.out.print("종류: ");
            
            int select = -1;
            try { select = scan.nextInt(); scan.nextLine(); }
            catch (Exception e) { scan.nextLine(); }

            switch (select) {
                case 1: {
                    System.out.print("차량 모델: ");
                    String model = scan.nextLine();

                    System.out.print("차량 번호: ");
                    String licensePlate = scan.nextLine();

                    System.out.print("차량 무게: ");
                    int weight = -1;
                    while (weight == -1) {
                        try { weight = scan.nextInt(); scan.nextLine(); }
                        catch (Exception e) { scan.nextLine(); }
                    }

                    System.out.print("차량 높이 (cm 단위): ");
                    int height = -1;
                    while (height == -1) {
                        try { height = scan.nextInt(); scan.nextLine(); }
                        catch (Exception e) { scan.nextLine(); }
                    }

                    System.out.print("장애인 차량 여부 (Y or N): ");
                    boolean hadDisabledPermit = scan.nextLine().toUpperCase().equals("Y");

                    vehicle = new Car(model, licensePlate, weight, height, hadDisabledPermit);
                    break;
                }
                
                case 2: {
                    System.out.print("차량 모델: ");
                    String model = scan.nextLine();

                    System.out.print("차량 번호: ");
                    String licensePlate = scan.nextLine();

                    System.out.print("차량 무게: ");
                    int weight = -1;
                    while (weight == -1) {
                        try { weight = scan.nextInt(); scan.nextLine(); }
                        catch (Exception e) { scan.nextLine(); }
                    }

                    System.out.print("차량 높이 (cm 단위): ");
                    int height = -1;
                    while (height == -1) {
                        try { height = scan.nextInt(); scan.nextLine(); }
                        catch (Exception e) { scan.nextLine(); }
                    }

                    System.out.print("장애인 차량 여부 (Y or N): ");
                    boolean hadDisabledPermit = scan.nextLine().toUpperCase().equals("Y");

                    vehicle = new ElectricCar(model, licensePlate, weight, height, hadDisabledPermit, 100);
                    break;
                }

                case 3: {
                    System.out.print("차량 모델: ");
                    String model = scan.nextLine();

                    System.out.print("차량 번호: ");
                    String licensePlate = scan.nextLine();

                    System.out.print("차량 무게: ");
                    int weight = -1;
                    while (weight == -1) {
                        try { weight = scan.nextInt(); scan.nextLine(); }
                        catch (Exception e) { scan.nextLine(); }
                    }

                    System.out.print("차량 높이 (cm 단위): ");
                    int height = -1;
                    while (height == -1) {
                        try { height = scan.nextInt(); scan.nextLine(); }
                        catch (Exception e) { scan.nextLine(); }
                    }

                    System.out.print("장애인 차량 여부 (Y or N): ");
                    boolean hadDisabledPermit = scan.nextLine().toUpperCase().equals("Y");

                    vehicle = new Motorcycle(model, licensePlate, weight, height, hadDisabledPermit);
                    break;
                }

                case 4: {
                    System.out.print("차량 모델: ");
                    String model = scan.nextLine();

                    System.out.print("차량 번호: ");
                    String licensePlate = scan.nextLine();

                    System.out.print("차량 무게: ");
                    int weight = -1;
                    while (weight == -1) {
                        try { weight = scan.nextInt(); scan.nextLine(); }
                        catch (Exception e) { scan.nextLine(); }
                    }

                    System.out.print("차량 높이 (cm 단위): ");
                    int height = -1;
                    while (height == -1) {
                        try { height = scan.nextInt(); scan.nextLine(); }
                        catch (Exception e) { scan.nextLine(); }
                    }

                    System.out.print("최대 적재량: ");
                    int load = -1;
                    while (load == -1) {
                        try { load = scan.nextInt(); scan.nextLine(); }
                        catch (Exception e) { scan.nextLine(); }
                    }

                    System.out.print("장애인 차량 여부 (Y or N): ");
                    boolean hadDisabledPermit = scan.nextLine().toUpperCase().equals("Y");

                    vehicle = new Truck(model, licensePlate, weight, height, hadDisabledPermit, load);
                    break;
                }
            
                default:
                    System.out.println("오류가 발생했습니다.");
                    break;
            }
        }

        return vehicle;
    }

    // ============

    public void adminPage(Person person, ParkingSystem parkingSystem, CarRentalSystem carRentalSystem) {
        if (!(person instanceof Admin)) {
            System.out.println("관리자가 아닙니다. 관리자 로그인 후 접근할 수 있습니다.");
            System.out.println();
            return;
        }

        System.out.println("┌───┬────────────────────┐┌───┬────────────────────┐");
        System.out.println("│ 1 │ 주차장 관리        ││ 0 │ 뒤로               │");
        System.out.println("├───┼────────────────────┤└───┴────────────────────┘");
        System.out.println("│ 2 │ 렌터카 관리        │");
        System.out.println("└───┴────────────────────┘");

        while (true) {
            System.out.print("메뉴 선택: ");

            int select = -1;
            try { select = scan.nextInt(); scan.nextLine(); }
            catch (Exception e) { scan.nextLine(); }

            switch (select) {
                case 0:
                    return;

                case 1: {
                    parkingSystem.printMap();
                    System.out.println();

                    System.out.print("기본 시간 설정 (단위: 분): ");
                    int baseMinutes = -1;
                    try { baseMinutes = scan.nextInt(); scan.nextLine(); }
                    catch (Exception e) { scan.nextLine(); }
                    if (baseMinutes < 0) {
                        System.out.println("오류가 발생했습니다.");
                        break;
                    }

                    System.out.print("기본 요금 설정: ");
                    int baseFee = -1;
                    try { baseFee = scan.nextInt(); scan.nextLine(); }
                    catch (Exception e) { scan.nextLine(); }
                    if (baseFee < 0) {
                        System.out.println("오류가 발생했습니다.");
                        break;
                    }

                    System.out.print("추가 시간 요금 설정: ");
                    int extraFeePerHour = -1;
                    try { extraFeePerHour = scan.nextInt(); scan.nextLine(); }
                    catch (Exception e) { scan.nextLine(); }
                    if (extraFeePerHour < 0) {
                        System.out.println("오류가 발생했습니다.");
                        break;
                    }

                    parkingSystem.setFeePolicy(person, baseMinutes, baseFee, extraFeePerHour);
                    break;
                }

                case 2:
                    adminRental(carRentalSystem);
                    break;

                default:
                    System.out.println("메뉴가 존재하지 않습니다. 다시 입력해주세요.");
                    break;
            }
        }
    }

    public void adminRental(CarRentalSystem carRentalSystem) {
        System.out.println("┌───┬────────────────────┬───┬────────────────────┐┌───┬────────────────────┐");
        System.out.println("│ 1 │ 차량 현황          │ 3 │ 차량 삭제          ││ 0 │ 뒤로               │");
        System.out.println("├───┼────────────────────┼───┼────────────────────┤└───┴────────────────────┘");
        System.out.println("│ 2 │ 차량 등록          │ 4 │ 요금 수정          │");
        System.out.println("└───┴────────────────────┴───┴────────────────────┘");

        while (true) {
            System.out.print("렌터카 관리 메뉴 선택: ");

            int select = -1;
            try { select = scan.nextInt(); scan.nextLine(); }
            catch (Exception e) { scan.nextLine(); }

            switch (select) {
                case 0:
                    return;

                case 1:
                    carRentalSystem.printRentalCars();
                    System.out.println();

                    carRentalSystem.printActiveRentals();
                    System.out.println();
                    break;

                case 2: {
                    Vehicle newVehicle = inputVehicle();

                    System.out.print("렌터카 ID: ");
                    String id = scan.nextLine();

                    System.out.print("일일 요금: ");
                    int dailyRate = -1;
                    try { dailyRate = scan.nextInt(); scan.nextLine(); }
                    catch (Exception e) { scan.nextLine(); }
                    if (dailyRate < 0) {
                        System.out.println("오류가 발생했습니다.");
                        break;
                    }

                    carRentalSystem.addRental(new RentalCar(id, dailyRate, newVehicle));
                    break;
                }

                case 3: {
                    System.out.print("렌터카 ID: ");
                    String id = scan.nextLine();

                    if (carRentalSystem.removeRental(id)) System.out.println("삭제 완료했습니다.");
                    else System.out.println("삭제 실패했습니다. 없는 ID이거나 대여 중인 차량입니다.");
                    break;
                }

                case 4: {
                    System.out.print("렌터카 ID: ");
                    String id = scan.nextLine();

                    RentalCar car = carRentalSystem.findRentalCar(id);
                    if (car == null || !car.isAvailable()) {
                        System.out.println("수정 실패했습니다. 없는 ID이거나 대여 중인 차량입니다.");
                        break;
                    }

                    System.out.print("일일 요금 (현재: " + car.getDailyRate() + "원): ");
                    int dailyRate = -1;
                    try { dailyRate = scan.nextInt(); scan.nextLine(); }
                    catch (Exception e) { scan.nextLine(); }
                    if (dailyRate < 0) {
                        System.out.println("오류가 발생했습니다.");
                        break;
                    }

                    if (car.setDailyRate(dailyRate)) System.out.println("수정했습니다.");
                    break;
                }

                default:
                    System.out.println("메뉴가 존재하지 않습니다. 다시 입력해주세요.");
                    break;
            }
        }
    }

    // ============

    public void parkingLot(ParkingSystem parkingSystem, Customer person) {
        parkingSystem.printMap();

        System.out.println();

        Vehicle vehicle = person.getVehicle();
        if (vehicle == null) {
            if (person.getRentalCar() != null) {
                System.out.println("렌터카입니다. 반납 전 출차해야 합니다.");
                vehicle = person.getRentalCar().getRentalCar().getVehicle();
            }
            else {
                System.out.println("차량이 없습니다.");
                return;
            }
        }
        else if (person.getRentalCar() != null) {
            int select = -1;
            while (select == -1) {
                System.out.print("차량을 선택해주세요. (자가 차량: 1, 렌터카: 2): ");
                
                try { select = scan.nextInt(); scan.nextLine(); }
                catch (Exception e) { scan.nextLine(); }

                if (select == 1) {
                    vehicle = person.getVehicle();
                    break;
                }
                else if (select == 2) {
                    System.out.println("렌터카입니다. 반납 전 출차해야 합니다.");
                    vehicle = person.getRentalCar().getRentalCar().getVehicle();
                    break;
                }
                select = -1;
            }
        }

        // 주차한 차량 없음
        if (!vehicle.isParked()) {
            System.out.print("주차할 자리를 입력해주세요(주차장 나가기: \"none\"): ");
            String id = null;
            while (id == null) {
                id = scan.nextLine();

                if (id.equals("none")) break;

                ParkingSession session = parkingSystem.parking(vehicle, id);
                if (session != null) {
                    System.out.println("주차 완료했습니다.");
                }
                else {
                    id = null;
                    System.out.println("주차 실패했습니다. 주차장 자리를 다시 확인해주세요.");
                }
            }
        }

        // 주차한 차량 있음
        else {
            System.out.print("현재 요금은 " + parkingSystem.exitFee(vehicle.getParkingSession()) + "원입니다. 출차할까요? (Y or N): ");
            if (scan.nextLine().toUpperCase().equals("Y")) {
                parkingSystem.exitParking(vehicle.getParkingSession());
            }
        }
    }

    // ============

    public void carRental(CarRentalSystem carRentalSystem, Customer person) {
        
        // 렌트한 차량 없는 경우
        if (person.getRentalCar() == null) {
            carRentalSystem.printRentalCars();

            System.out.print("렌트할 차량을 입력해주세요(렌트하지 않기: \"none\"): ");

            String id = null;
            while (id == null) {
                id = scan.nextLine();

                if (id.equals("none")) return;

                System.out.print("대여 기간을 입력해주세요: ");
                int days = -1;
                while (days <= 0) {
                    try { days = scan.nextInt(); scan.nextLine(); }
                    catch (Exception e) { scan.nextLine(); }
                }


                RentalCarSession session = carRentalSystem.rentCar(person, id, LocalDateTime.now().plusDays(days));
                if (session != null) {
                    System.out.println("렌트 완료했습니다.");
                }
                else {
                    id = null;
                    System.out.println("렌트 실패했습니다. 입력한 정보를 다시 확인해주세요.");
                }
            }
        }

        // 렌트한 차량이 있는 경우
        else {
            System.out.println("현재 렌트 정보: " + person.getRentalCar().getRentalCar().getId() + " | " + person.getRentalCar().getExpectedEnd().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) + "까지 반납");

            if (person.getRentalCar().isOverdue()) System.out.print("현재 연체중입니다. ");
            System.out.println("차량을 반납할까요? (Y or N)");

            if (scan.nextLine().toUpperCase().equals("Y")) {
                int fee = carRentalSystem.returnCar(person.getRentalCar());
                if (fee != -1) {
                    System.out.println("반납 완료하였습니다. 요금: " + fee + "원");
                }
            }
        }
    }

    // ============

    public void run(ParkingSystem parkingSystem, CarRentalSystem carRentalSystem) {
        run(parkingSystem, carRentalSystem, null);
    }

    public void run(ParkingSystem parkingSystem, CarRentalSystem carRentalSystem, Person user) {
        if (user == null) user = login();
        welcome(user);

        Menu menu;
        while ((menu = selectMenu()) != Menu.EXIT) {
            switch (menu) {
                case Menu.MY_INFO:
                    myInfo(user);
                    break;
                
                case Menu.ADMIN_PAGE:
                    adminPage(user, parkingSystem, carRentalSystem);
                    break;
                
                case Menu.PARKING_LOT:
                    if (user instanceof Customer) parkingLot(parkingSystem, (Customer)user);
                    else System.out.println("관리자 계정으로 로그인한 상태입니다.");
                    break;

                case Menu.RENTAL_CAR:
                    if (user instanceof Customer) carRental(carRentalSystem, (Customer)user);
                    else System.out.println("관리자 계정으로 로그인한 상태입니다.");
                    break;
            
                default:
                    break;
            }
        }
    }
}
