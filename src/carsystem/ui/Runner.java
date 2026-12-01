package carsystem.ui;

import java.util.Scanner;

import carsystem.common.person.Admin;
import carsystem.common.person.Customer;
import carsystem.common.person.Person;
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
                return new Admin();  // TODO: 추후 이름 등 유저 정보 전달
            }
        }

        System.out.print("운전면허 번호: ");
        String licenseNumber = scan.nextLine();

        System.out.print("차량이 있나요? (Y or N): ");
        if (scan.nextLine().toUpperCase().equals("Y")) {
            // TODO: 차량 정보 받아서 객체로 만들어야 함
        }

        // TODO: 추후 이름 등 유저 정보 전달
        return new Customer();
    }

    public void welcome(Person person) {
        String name = "TEST";  // TODO: person.getName();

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
                int select = scan.nextInt();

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
            
                default:
                    break;
            }
        }
    }
}
