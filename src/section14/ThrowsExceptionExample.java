package section14;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ThrowsExceptionExample {
    static void CheckYourSelf(Scanner scan) throws InputMismatchException, NullPointerException {

        // throw 예외 던지기 : 메서드를 호출하는 쪽에 명시적으로 예외처리를 해야 한다는 것을 알려주는 목적을 가짐 
        // 예외처리를 고려하도록 유도, 코드의 안정성 높여주는 효과 
        // 콤마로 여러 개 예외 클래스 사용 가능 
        System.out.println("1.사람과 어울리는 것이 좋다. 2. 혼자 있는 것이 좋다. ");
        System.out.print("선택 >> ");
        int check = scan.nextInt();

        if (check == 1) {
            System.out.println("당신은 ENFP");
        } else {
            System.out.println("당신은 ISFP");
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        try{
        System.out.println("===성격 유형 검사 ===");
        ThrowsExceptionExample.CheckYourSelf(scan);
        } catch (InputMismatchException e) {
            System.out.println("숫자만 입력 가능합니다. ");
        } finally {
        scan.close();
        System.out.println("프로그램 종료");
    }
}
}
