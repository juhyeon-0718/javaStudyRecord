package Section02;

public class Ex02_24 {
    public static void main(String[] args) {
        // 실수형 -> 정수형으로 형 변환 
        // double -> int: (int) 붙여주기 
        double pi = 3.14;
        int intpi = (int) pi; //강제 형변환, 유실 값 존재 
        System.out.println(intpi); //3

        // 정수형 -> 실수형 형변환 
        // int -> double 
        int num = 1;
        double doubleNum = (double) num; //자동 형변환 
        // double doubleNum = num;과 같이 소괄호를 붙여도, 안붙여도 유실되는 값이 없음. 
        System.out.println(doubleNum); //1.0

        // int -> float 
        float floatNum = num;
        System.out.println(floatNum); //1.0

        /* 유실되는 값이 없을 경우엔 소괄호 생략 가능함
        형변환은 자동 형변환, 강제 형변환으로 나뉨 
        크기순 : byte < short, char < int < long <  float < double */
    }
} 
