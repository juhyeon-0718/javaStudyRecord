package Section12._interface;

public class Person {
  Phone p;

    Person (Phone p){
        this.p = p;
    }

    void turnOnPhone() {
        p.powerOn();
    }

    public void watchUtube() {
        System.out.println("유튜브를 보고 있습니다.");
    }
}
