package Section02;

/*  강제/자동 항변환
    - 크기순 정렬: byte < short, char < int < long <  float < double 
      -> 오름차순: 자동 형변환(업 캐스팅, 묵시적 형 변환), 내림차순(다운 캐스팅, 명시적 형 변환): 강제 형변환 */
public class Ex02_25 {
    public static void main(String[] args) {
        // 1 literal 값은 long 타입이라 자동 형변환 불가 
        int num1 = (int) 1L; // 강제 형변환 
        System.out.println(num1); 

        int num2 = 1; // 1 literal값은 int (자바에선 int가 기본값)
        double num3 = num2; // 자동 항변환 
        System.out.println(num3); // 1.0

        long num4 = (long) num3; // 강제 항변환 
        System.out.println(num4); // 1

    }
    
}
