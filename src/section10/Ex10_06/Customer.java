package section10.Ex10_06;

public class Customer extends Person { // 부모클래스의 생성자 반드시 구현해줘야 함
    int memberId;

    Customer(String name, int age, int memberId) {
        // this.name = name;
        // this.age = age;
        super(name, age); // 부모클래스의 생성자가 정의되어 있다면 반드시 super(); 함수를 사용하여 호출
        this.memberId = memberId;
    }

    void enter() {
        System.out.println("회원번호: " + memberId + ", " + name + " (" + age + "세)" + " 님 입장하십니다. ");
    }
}
