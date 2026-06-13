package section10.Ex10_24;

public class Bus extends Car {
    int peopleNum;

    Bus(int peopleNum) {
        this.peopleNum = peopleNum;

    }

    void takePerson() {
        System.out.println("승객이 버스에 탑니다. ");
        peopleNum ++;
        System.out.println("현재 승객 " + peopleNum + "명을 태우는 중입니다. ");

    }

}
