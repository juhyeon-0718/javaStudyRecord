package Section05;
/* for문: 반복횟수 알 수 있을 때 사용 
for (초기화식; 조건식; 증감식) {실행코드;}
문제: 1~10 합 출력  */
public class Ex05_01 {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i <= 10; i++ ){
        sum = sum + i;
    }
    System.out.println("sum = " + sum);
    }
}