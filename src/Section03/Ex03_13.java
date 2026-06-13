package Section03;
// 관계 연산자: 대소 연산자(> , >=, <. <=), 등가 연산자 (==: 같다, !=: 같지않다) -> boolean 값으로 출력  
public class Ex03_13 {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.println(a > b);
        System.out.println(a < b);
        System.out.println(a == b);
        System.out.println(a != b);
        
        System.out.println("---------------");
        System.out.println("1 > 2 -> " + (1 > 2));
        System.out.println("1 >= 2 -> " + (1 >= 2));
        System.out.println("1 <= 2 -> " + (1 <= 2));
        System.out.println("1 == 2 -> " + (1 == 2));
        System.out.println("1 != 2 -> " + (1 != 2));
        

        // 증감 연산자 +  비교 연산자 : 증감 연산자(단항 연산자) -> 비교 연산자 (이항 연산자)
        System.out.println("--------------");
        int num = 2;
        System.out.print("1 >= --num -> ");
        System.out.println(1 >= --num ); // 1 >= 1
    }
}
