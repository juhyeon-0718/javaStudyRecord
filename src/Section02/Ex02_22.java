package Section02;

public class Ex02_22 {
    public static void main(String[] args) {
        // 정수형 -> 정수형 형 변환 
        // ex: int -> byte 
        int num1 = 10;
        byte num2 = (byte) num1;

        System.out.println(num2);
        
        // byte의 오버플로우 
        int num3 = 128;
        byte num4 = (byte) num3;

        System.out.println(num4); // -128로 오버플로우 발생. byte는 -127 ~ 127까지만 표현 가능
    }
    
}
