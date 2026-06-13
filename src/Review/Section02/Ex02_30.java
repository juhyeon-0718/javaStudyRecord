package Review.Section02;
import java.util.Scanner; 

public class Ex02_30 {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

        System.out.print("당신의 나이를 입력하세요: ");
        int age = scanner.nextInt();

        System.out.printf("당신의 나이는 %d세입니다." , age);

        scanner.close();
    }
}
