package Section12.Practice;

abstract class Bike {
    int wheel;

    Bike(int wheel) {
        this.wheel = wheel;
    }

    void info() {
        System.out.println("이 자전거는 " + wheel +"발 자전거 입니다. ");
    }

    abstract int getWheel();
}

class ChildBike extends Bike {
    ChildBike(int wheel) {
        super(wheel);
    }

    @Override
    int getWheel() {
        return wheel;
    }
}
public class practice12_02 {
    public static void main(String[] args) {
        Bike b = new ChildBike(2);

        ChildBike cb = new ChildBike(4);
        cb.info();
    }
    
}
