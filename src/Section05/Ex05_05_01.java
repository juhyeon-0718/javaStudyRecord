package Section05;
// Ex05_02를 while문으로 Refactoring
public class Ex05_05_01 {
    public static void main(String[] args) {
        int sum = 0;
        int num = 1;

        while (num <= 100) {

            if (num % 2 == 0) {
                sum += num;
                System.out.println("num = " + num + ", sum = " + sum);
            }
            num++;

        }

    }

}
