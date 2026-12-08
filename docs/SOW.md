# 프로젝트 작업 명세서

## **1\. 프로젝트 개요**

### **1.1 프로젝트 주제**

자동차 관리 시스템 통합 프로젝트

### **1.2 프로젝트 목적**

주차 관리 시스템과 렌터카 관리 시스템을 통합하여 차량 정보, 주차 공간, 차량 예약, 대여 및 반납, 요금 정산, 정비 등의 업무를 효율적으로 관리할 수 있는 시스템을 개발한다.

### **1.3 개발 환경**

- 개발 언어: Java
- 개발 방식: 객체지향 프로그래밍
- 개발 인원: 2명
- 백엔드 담당: 이수아
- 프론트엔드 담당: 김성준
- 소스 코드 관리: [GitHub](https://github.com/SWE3013-TEAM/PROJECT)

### **1.4 시스템 구성**

시스템은 크게 주차 관리 시스템과 렌터카 관리 시스템으로 구성한다.

- 주차 관리 시스템: 차량 입출차, 주차 공간 배정, 주차 요금 정산 및 정기권 관리
- 렌터카 관리 시스템: 차량 및 고객 관리, 예약, 대여, 반납, 요금 정산 및 정비 관리

두 시스템은 공통 차량 정보를 활용하며, 각 시스템의 업무 처리 및 데이터 관리는 독립적인 서비스로 구성한다.

---

## 2\. 시스템 요구사항

### 2.1 주차 관리 시스템

| 기능 ID | 기능명 | 요구사항 | 구현 여부 |
| --- | --- | --- | --- |
| PARK-01 | 차량 관리 | 차량의 등록, 수정, 삭제 및 조회 기능을 제공한다. | ✅ 구현 |
| PARK-02 | 주차 공간 관리 | 주차 공간의 위치, 번호 및 사용 가능 여부를 관리한다. | ✅ 구현 |
| PARK-03 | 입출차 관리 | 차량의 입차 및 출차 시간을 기록하고 주차 상태를 관리한다. | ✅ 구현 |
| PARK-04 | 요금 정산 | 주차 시간을 기준으로 요금을 계산한다. | ✅ 구현 |
| PARK-05 | 정기권 관리 | 정기권 등록, 이용 기간 및 만료 여부를 관리한다. | ❌ 미구현 |
| PARK-06 | 주차 현황 | 전체 주차 공간, 사용 중인 공간 및 잔여 공간을 조회한다. | ✅ 구현 |
| PARK-07 | 관리자 기능 | 관리자의 권한에 따라 차량, 주차 공간 및 요금 정책을 관리한다. | ✅ 구현 |
| PARK-08 | 주차 구역 관리 | 차량 유형에 따라 주차 구역을 구분하고 구역별 이용 가능 공간을 관리한다. | ✅ 확장 기능 |
| PARK-09 | 예약 시스템 | 사용자가 원하는 시간과 주차 구역을 선택하여 예약 및 취소할 수 있다. | 🟡 확장 기능 |

### 2.2 렌터카 관리 시스템

| 기능 ID | 기능명 | 요구사항 | 구현 여부 |
| --- | --- | --- | --- |
| RENT-01 | 차량 관리 | 차량 등록, 수정, 삭제 및 차량 상태 조회 기능을 제공한다. | ✅ 구현 |
| RENT-02 | 고객 관리 | 고객 정보 및 운전면허 정보를 관리한다. | ✅ 구현 |
| RENT-03 | 예약 관리 | 차량 및 대여 기간을 선택하여 예약, 조회 및 취소할 수 있다. | ❌ 미구현 |
| RENT-04 | 대여 관리 | 차량의 대여 처리 및 대여 계약을 생성한다. | ✅ 구현 |
| RENT-05 | 반납 관리 | 반납 시간을 기록하고 반납 처리한다. | ✅ 구현 |
| RENT-06 | 요금 관리 | 대여 기간 및 차종에 따른 대여 요금을 계산한다. | ✅ 구현 |
| RENT-07 | 연체 관리 | 반납 예정 시간을 초과한 대여 건을 확인하고 연체료를 계산한다. | ✅ 구현 |
| RENT-08 | 정비 관리 | 차량의 정비 및 수리 이력을 기록하고 정비 중인 차량의 대여를 제한한다. | 🟡 확장 기능 |
| RENT-09 | 통계 관리 | 차량별 대여 횟수, 이용률, 대여 건수 및 매출을 집계한다. | 🟡 확장 기능 |
| RENT-10 | 요금 적용 | 차량 등급별 요금 정책을 적용하여 대여 요금을 차등 계산한다. | 🟡 확장 기능 |
| RENT-11 | 등급별 혜택 | 고객의 이용 실적에 따라 회원 등급을 구분하고 할인 및 혜택을 적용한다. | 🟡 확장 기능 |

---

## **3\. 시스템 아키텍처**

### **3.1 전체 시스템 구조**

#### 3.1.1 주차 관리 시스템

```jsx
Vehicle (추상 클래스)
├── Car
├── ElectricCar
└── Motorcycle

ParkingLot
├── ParkingFloor
│    └── ParkingSpace
│
├── ParkingTicket
├── ParkingSession
└── ParkingFeeCalculator

Membership
├── RegularPass
└── DiscountPass
```

### 3.1.2 렌터카 관리 시스템

```jsx
Vehicle (추상 클래스)
 ├── Sedan
 ├── SUV
 ├── ElectricVehicle
 └── Van

Customer
 ├── RegularCustomer
 └── VIPCustomer

Rental
 ├── RentalReservation
 ├── RentalContract
 └── ReturnRecord

Payment
 ├── RentalFee
 ├── InsuranceFee
 └── PenaltyFee

VehicleManagement
 ├── VehicleService
 ├── MaintenanceService
 └── AccidentService
```

### 3.2 상속 계층

```jsx
Vehicle (abstract)
 ├── Car
  	  └── ElectricCar
 ├── Truck
 └── Motorcycle

Rentable (Interface)
 ├── ParkingSpot (abstract)
			 └── RegularSpot
			 └── ChargingSpot
			 └── DisabledSpot
 └── RentalCar

RentableStatus (Enum)

Person (abstract)
 ├── Customer
 └── Admin

RentalSystem
 ├── ParkingSystem
 └── CarRentalSystem

RentalSession
 ├── ParkingSession
 └── RentalCarSession
```

---

## **4\. 클래스 설계**

### 4.1 Vehicle (Abstract)

- String `model` — 모델명
- String `licensePlate` — 번호판
- int `weight` — 중량
- int `height` — 높이
- bool `hasDisabledPermit` — 장애인 차량 증표 보유 여부
- Customer `owner` — 소유 고객

#### ElectricCar

- int `battery` — 배터리 잔량
- void `charge()` — 충전

#### Truck

- int `load` — 적재량

### 4.2 Rentable (Interface)

- String `id` — 식별자
- bool `isAvailable()` — 사용 가능 여부

#### ParkingSpot

- Vehicle? `parkedVehicle` — 주차된 차량
- bool `park(Vehicle)` — 주차
- void `leave()` — 출차

#### RentalCar

- bool `rented` — 대여 중 여부
- int `mileage` — 주행거리
- int `fuelLevel` — 연료량
- Vehicle `getVehicle()` — 차량 반환

### 4.3 Person (abstract)

- String `id` — 식별자
- String `name` — 이름

#### Customer

- String `licenseNumber` — 면허 번호
- Vehicle? `vehicle` — 보유 차량
- ParkingSession? `parking` — 주차 세션
- RentalCarSession? `rentalCar` — 렌터카 세션

### 4.4 RentalSystem

- Admin `admin` — 관리자
- RentalSession `getSession(Vehicle)` — 차량의 세션 조회
- void `printSystem()` — 시스템 출력

#### ParkingSystem

- List<ParkingSpot> `spots` — 주차 자리 목록
- int `baseMinutes` — 기본 시간
- int `baseFee` — 기본 요금
- int `extraFeePerHour` — 시간당 추가 요금
- void `printMap(int)` — 주차 현황 출력
- bool `isParked(Vehicle)` — 주차 여부
- RentalSession? `parking(Vehicle, int)` — 주차 및 세션 발급
- Vehicle `exit(RentalSession)` — 출차 및 차량 반환
- void `setFeePolicy(Admin, int, int, int)` — 요금 정책 설정

#### CarRentalSystem

- List<Vehicle> `cars` — 렌터카 목록
- RentalCarSession `rent(Customer)` — 대여 및 세션 발급
- void `returnCar()` — 반납

### 4.5 RentalSession

- LocalDateTime `startTime` — 시작 시각
- LocalDateTime `endTime` — 종료 시각
- ToIntBiFunction<LocalDateTime, LocalDateTime> `calc` — 요금 계산 함수
- int `calculateFee()` — 요금 계산

#### ParkingSession

- bool `isActive()` — 진행 중 여부

#### RentalCarSession

- LocalDateTime `expectedEnd` — 반납 예정 시각
- bool `isOverdue()` — 연체 여부

---

# 5\. 확장 기능

기본 기능 구현 완료 후 추가적으로 구현 필요시 개발

## 5.1 주차 관리 시스템

- 장애인 및 전기차 전용 주차 구역 관리
- 전기차 충전 구역 관리
- 주차 공간 예약 및 취소
- 주차 구역별 이용 현황 조회
- 주차 요금 정산 내역 관리
- 주차 이용 기록 관리

## 5.2 렌터카 관리 시스템

- 차량 등급별 요금 차등 적용
- 고객 등급별 할인 및 혜택 적용
- 고객 이용 실적에 따른 회원 등급 변경
- 고객 대여 이력 관리
- 반납 시 주행거리 및 연료량 기록
- 보험 및 추가 옵션에 따른 요금 계산
- 차량 정비 및 수리 이력 기록, 정비 중 차량 대여 제한
- 차량별 대여 횟수, 이용률, 대여 건수 및 매출 통계

확장 기능은 기본 기능의 완성도와 개발 일정을 고려해 구현 여부를 결정함.

---

# 6\. 유스케이스 다이어그램

```mermaid
flowchart LR
    Customer(["👤 고객<br/>(Customer)"])
    Admin(["👤 관리자<br/>(Admin)"])

    subgraph PS["주차 관리 시스템 (ParkingSystem)"]
        UC_PARK(["주차"])
        UC_EXIT(["출차"])
        UC_MAP(["주차 현황 조회"])
        UC_PFEE(["요금 정책 설정"])
        UC_PCHECK(["주차 가능 여부 검사"])
        UC_EMPTY(["빈 자리 확인"])
        UC_CHG(["전기차 전용 자리 검사"])
        UC_DIS(["장애인 차량 자리 검사"])
        UC_LEAVE(["자리 비움 및 차량 반환"])
        UC_SPOT(["주차 자리 관리"])
    end

    subgraph RS["렌터카 관리 시스템 (CarRentalSystem)"]
        UC_RENT(["렌터카 대여"])
        UC_RETURN(["렌터카 반납"])
        UC_RFEE(["요금 정책 설정"])
        UC_RCHECK(["대여 가능 여부 확인"])
        UC_RRETURN(["렌터카 반환 처리"])
        UC_RECORD(["주행거리·연료량 기록"])
        UC_OVERDUE(["연체 확인"])
        UC_OVERLIST(["연체 목록 조회"])
    end

    subgraph COMMON["공통 (RentalSystem / RentalSession)"]
        UC_ISSUE(["세션 발급"])
        UC_SESSION(["세션 조회"])
        UC_FEE(["요금 계산"])
        UC_SYSTEM(["시스템 현황 조회"])
        UC_VEHMGR(["차량 관리"])
        UC_VEHQ(["차량 조회"])
        UC_HIST(["고객 정보·이용 이력 조회"])
        UC_STAT(["통계 조회"])
        UC_RATE(["대여 횟수·이용률 집계"])
        UC_SALES(["매출 집계"])
    end

    Customer --- UC_PARK
    Customer --- UC_EXIT
    Customer --- UC_MAP
    Customer --- UC_VEHQ
    Customer --- UC_RENT
    Customer --- UC_RETURN
    Customer --- UC_HIST

    Admin --- UC_PFEE
    Admin --- UC_RFEE
    Admin --- UC_SPOT
    Admin --- UC_VEHMGR
    Admin --- UC_VEHQ
    Admin --- UC_OVERLIST
    Admin --- UC_SYSTEM
    Admin --- UC_HIST
    Admin --- UC_STAT

    UC_PARK -.->|"«포함»"| UC_PCHECK
    UC_PARK -.->|"«포함»"| UC_ISSUE
    UC_PCHECK -.->|"«포함»"| UC_EMPTY
    UC_CHG -.->|"«확장»"| UC_PCHECK
    UC_DIS -.->|"«확장»"| UC_PCHECK

    UC_EXIT -.->|"«포함»"| UC_SESSION
    UC_EXIT -.->|"«포함»"| UC_FEE
    UC_EXIT -.->|"«포함»"| UC_LEAVE

    UC_RENT -.->|"«포함»"| UC_RCHECK
    UC_RENT -.->|"«포함»"| UC_ISSUE

    UC_RETURN -.->|"«포함»"| UC_SESSION
    UC_RETURN -.->|"«포함»"| UC_OVERDUE
    UC_RETURN -.->|"«포함»"| UC_FEE
    UC_RETURN -.->|"«포함»"| UC_RRETURN
    UC_RRETURN -.->|"«포함»"| UC_RECORD

    UC_OVERLIST -.->|"«포함»"| UC_OVERDUE
    UC_STAT -.->|"«포함»"| UC_RATE
    UC_STAT -.->|"«포함»"| UC_SALES
```

---
