package Section02;

public class Ex02_12 {
    public static void main(String[] args) {
        int num1 = 0110; //앞에 0을 붙이면 뒷자리는 8진수로 변함 
        System.out.println("num1 = " + num1);

        int num2 = 0x110; //앞에 0x을 붙이면 뒷자리는 16진수로 변함 
        System.out.println("num2 = " + num2);

        int num3 = 0b110; //앞에 0b을 붙이면 뒷자리는 2진수로 변함, b= binary(2진법)의 약자 
        System.out.println("num3 = " + num3);
    }
    
}
