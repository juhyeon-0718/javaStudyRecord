package Section02;
// 정수형 char = > int , int => char  
public class Ex02_14 {
    public static void main(String[] args) {
        char alphaA = 'A'; // char은 문자 하나. 따옴표로 변수 선언함 
        System.out.println("alphaA = " + alphaA);

        int intA = alphaA; //  'A'의 코드 포인트 65 할당 
        System.out.println("intA = " + intA);

        int intB = 'B'; // 'B'의 코드 포인트 66 
        System.out.println("intB = " + intB);

        char alphaB = (char) intB; 
        System.out.println("alphaB = " + alphaB);
        System.out.println("alphaB + 1 = " + (alphaB + 1));

    }
}
