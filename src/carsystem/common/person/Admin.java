package carsystem.common.person;

public class Admin extends Person {
    //별도의 속성은 없음. Admin은 Person의 속성을 그대로 사용할 예정
    
    public Admin(String name, String id) {
        super(name, id);
    }

    //기능 또한 별도로 작성하지 않음. 
    //관리자 기능은 각 system에서 권한 확인을 할 예정
}
