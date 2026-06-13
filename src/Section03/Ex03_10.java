package Section03;

public class Ex03_10 {
    public static void main(String[] args) {
        double num1 = 0.123;
        int num2 = 1;
        System.out.println("num1 + num2 = " + (num1 + num2));
        System.out.println(1 + 0.123); // double 타입으로 자동 형변환

        System.out.println(" ---------------------------- ");
        
        // 표현 범위: 연산 결과가 쓰레기 값이 나오지 않도록 주의해야 한다. 
        System.out.println(1000000 * 1000000); //-727379968 (쓰레기 값)
    }
}

