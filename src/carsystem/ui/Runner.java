package carsystem.ui;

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

public class Runner {

    private Scanner scan = new Scanner(System.in);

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

            if (!name.equals("admin")) {
                break;
            }

            System.out.print("정말 관리자 계정으로 로그인 하시겠습니까? (Y or N): ");
            if (scan.nextLine().toUpperCase().equals("Y")) {
                return new Admin(name, name);
            }
        }

        System.out.print("운전면허 번호: ");
        String licenseNumber = scan.nextLine();

        Customer user = new Customer(name, name, licenseNumber);

        System.out.print("차량이 있나요? (Y or N): ");
        if (scan.nextLine().toUpperCase().equals("Y")) {
            System.out.println("* 승용차: 1, 전기차: 2, 오토바이: 3, 트럭: 4");
            
            Vehicle vehicle = null;
            while (vehicle == null) {
                System.out.print("종류: ");
                
                int select = scan.nextInt(); scan.nextLine();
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

            user.setVehicle(vehicle);
        }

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
        // TODO: 추후 내용 작성
    }

    // ============

    public void adminPage(Person person) {
        if (!(person instanceof Admin)) {
            System.out.println("관리자가 아닙니다. 관리자 로그인 후 접근할 수 있습니다.");
            System.out.println();
        }

        // TODO: 추후 내용 작성
    }

    // ============

    public void parkingLot(ParkingSystem parkingSystem, Customer person) {
        printParkingLotMap(parkingSystem);

        System.out.println();

        // 주차한 차량 없음
        if (!parkingSystem.isParked(person)) {
            if (person.getVehicle() == null) {
                System.out.println("사용 가능한 차량이 없습니다.");
                return;
            }

            System.out.print("주차할 자리를 입력해주세요(주차장 나가기: \"none\"): ");
            String id = null;
            while (id == null) {
                id = scan.nextLine();

                if (id.equals("none")) break;

                ParkingSession session = parkingSystem.parking(person, id);
                if (session != null) {
                    System.out.println("주차 완료했습니다.");
                    person.setParking(session);
                }
                else {
                    System.out.println("주차 실패했습니다. 주차장 자리를 다시 확인해주세요.");
                }
            }
        }

        // 주차한 차량 있음
        else {
            System.out.print("현재 요금은 " + parkingSystem.exitFee(person.getParking()) + "원입니다. 출차할까요? (Y or N): ");
            if (scan.nextLine().toUpperCase().equals("Y")) {
                parkingSystem.exitParking(person.getParking()); // TODO: 세션 종료는 어떤 객체가???
            }
        }
    }

    public void printParkingLotMap(ParkingSystem parkingSystem) {
        parkingSystem.printMap(1);  // TODO: 층 입력?

        // // TODO: TEST CODE
        // List<ParkingSpot> spots = new ArrayList<>();
        // spots.add(new RegularSpot("1번"));
        // spots.add(new RegularSpot("2번"));
        // spots.add(new RegularSpot("3번"));
        // spots.add(new RegularSpot("4번"));
        // spots.add(new RegularSpot("5번"));
        // spots.add(new RegularSpot("6번"));
        // spots.add(new RegularSpot("7번"));
        // spots.add(new RegularSpot("8번"));
        // spots.add(new RegularSpot("9번"));
        // spots.add(new RegularSpot("10번"));
        // spots.add(new RegularSpot("11번"));
        // spots.add(new RegularSpot("12번"));
        // spots.get(4).setAvailable(false);


        // // TODO: 시스템에서 받아오도록 수정
        // System.out.println("=      ===================================================");
        // int i = 0;
        // while (i < spots.size()) {
        //     System.out.print(i == 0 ? "| 입구 " : "|      ");
        //     int j = 0;
        //     for (; j < 10 && (i + j) < spots.size(); j++) System.out.print(spots.get(i + j).isAvailable() ? "| ✅ " : "| 🔴 ");
        //     for (int k = 0; j + k < 10; k++) System.out.print("|    ");
        //     System.out.println("| (" + spots.get(i).getId() + " ~ " + spots.get(i + j - 1).getId() + ")");
        //     i += 10;
            
        //     if (i % 20 == 10) System.out.println("|                                                        |");
        // }
        // System.out.println("==========================================================");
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
                    adminPage(user);
                    break;
                
                case Menu.PARKING_LOT:
                    if (user instanceof Customer) parkingLot(parkingSystem, (Customer)user);
                    else System.out.println("관리자 계정으로 로그인한 상태입니다.");
                    break;
            
                default:
                    break;
            }
        }
    }
}
