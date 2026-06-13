package Section12;

// 추상 클래스
// - 추상 메서드: 구현부가 없는 메서드
// - 추상 메서드가 1개라도 있으면 반드시 추상 클래스로 정의
//  - 사용목적: 공통적 필드, 메서드명 사용 강제 -> 표준화 
abstract class Animal {
    abstract void cry();

}

class Pig extends Animal {
    @Override
    void cry() {
        System.out.println("꿀꿀");
    }
}

class Cow extends Animal {
    @Override
    void cry() {
        System.out.println("음메");
    }
}

class Tiger extends Animal {
    @Override
    void cry() {
        System.out.println("어흥");
    }
}

class Farm {
    void sound(Animal animal) {
        animal.cry();
    }
}

public class Ex12_01 {
    public static void main(String[] args) {
        Farm f = new Farm();
        Pig p = new Pig();
        Cow c = new Cow();
        Tiger t = new Tiger();

        f.sound(p);
        f.sound(c);
        f.sound(t);

    }

}
