package section07;

public class Ex07_11 {
    public static void main(String[] args) {
        Family father = new Family();
        Family son = new Family();

        // 인스턴스 멤버 name은 객체 접근 가능
        father.name = "정주현"; 
        System.out.println(father.name);

        // 정적 멤버 address는 클래스 또는 객체로 접근 가능
        Family.address = "부산";
        
        // 정적변수는 객체를 통해 접근하기보다는 클래스를 통해 접근할 것
        System.out.println(Family.address);
        System.out.println(Family.address);
    }
}
