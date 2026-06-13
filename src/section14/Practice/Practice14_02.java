package section14.Practice;

import java.util.Scanner;

public class Practice14_02 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int count = 0;
        int data = 0;
        int sum = 0;
        while (count < 5) {
            try {
                System.out.print("숫자를 입력하세요: ");
                data = scan.nextInt();

                if (data < 0) {
                    throw new Exception();
                }
                sum += data;
                count++;
            } catch (Exception e) {
                System.out.println("음수는 입력할 수 없습니다.");
                scan.nextLine();
            }
        }
        System.out.print("숫자 합: " + sum);
        scan.close();
    }
}
