package Section12._interface;

public class Ex12_14 {
    public static void main(String[] args) {
        // 인터페이스 타입 사용 가능
        // 다형성 기능
        // Phone applePhone = new ApplePhone();
        // applePhone.powerOn();
        // //applePhone.powerOff();
        // applePhone.isOn();

        StarPhone sp1 = new StarPhone();
        Person kim1 = new Person(sp1);

        //Person kim2 = new Person(new StarPhone());

        kim1.turnOnPhone();
        kim1.watchUtube();

        
        Person james = new Person(new ApplePhone());
        james.turnOnPhone();
        james.watchUtube();
        james.watchUtube();
        james.watchUtube();
        james.watchUtube();
        james.watchUtube();
        james.watchUtube();
        james.watchUtube();
        james.watchUtube();
        james.watchUtube();
        james.watchUtube();
    }
}
