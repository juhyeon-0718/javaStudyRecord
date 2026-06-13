    package section10.Ex10_06;

public class Ex10_06 {
    public static void main(String[] args) {
        Person p1 = new Person("정주현", 25);
        System.out.println(p1.name);
        System.out.println(p1.age);

        Customer c1 = new Customer("정주현", 25, 1);
        c1.enter(); // 회원번호: 정주현 (25세) 님 입장하십니다. 

        Customer c2 = new Customer("김이남", 99, 2);
        c2.enter();
    }

}
