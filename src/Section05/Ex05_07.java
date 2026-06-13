package Section05;
//Continue문: 반복문의 나머지 부분 건너뛰고 다음 부분 진행 (반복 유지 )

public class Ex05_07 {
    public static void main(String[] args) {
        int sum = 0;

        for (int num = 1; num <= 100; num++) {

            if (num % 2 == 1) {
                continue; // 홀수인 경우 종료 후 다음 반복 실행하라 
            }
            sum += num;
            System.out.println("num = " + num + ", sum = "+ sum);
        }
    }
}
