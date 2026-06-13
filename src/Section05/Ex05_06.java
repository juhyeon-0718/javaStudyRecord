package Section05;
// do - while문 : 조건식의 결과와 상관없이 한번 실행
// ㄴ 구조: do {실행코드} while (조건식);

public class Ex05_06 {
    public static void main(String[] args) {
      int sum = 0;
      int num = 1;

      do { 
        sum += num;
        System.out.println("num = " + num + ", sum = " + sum);
        num++;
      } while (num <= 10);

      
    }
}