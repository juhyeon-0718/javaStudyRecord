package Section05;
// for문 (초기화식; 조건식; 증감식) {실행 코드}
public class Ex05_00 {
    public static void main(String[] args) {
        // 증감식을 사용하여 홀수 번만 출력 
        System.out.println("홀수번 : ");
        for (int num =1; num <= 100; num += 2) {
        System.out.print(num + "번 ");
        } 

        System.out.println();
        System.out.println("----------------------");
        System.out.println("짝수번");

        // 초기화 식 변경하여 짝수번만 출력 
        for (int num = 2; num <= 100; num +=2) { 
            System.out.print(num + " 번 ");
        }

        // 코드 정렬 단축키 alt + shift + f
    
    }
}

