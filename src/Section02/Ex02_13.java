package Section02;
    //실수형 변수 
public class Ex02_13 {
    public static void main(String[] args) {
        float num1 = 0.123456789f; // 실수형 float은 숫자 뒤에 f 붙여줘야 함, 실수 literal을 float으로 붙이기 위해 
        System.out.println("num1 = " + num1);

        double num2 = 0.123456789123456789; // 실수 literal의 기본 타입은 double 
        System.out.println("num2 = " + num2);

        double marathon = 42.195;
        float halfMarathon = 21.0975f;

        System.out.println("마라톤은 "+ marathon + "km를 달립니다.");
        System.out.println("하프마라톤은  "+ halfMarathon + "km를 달립니다.");
        
    }

}
