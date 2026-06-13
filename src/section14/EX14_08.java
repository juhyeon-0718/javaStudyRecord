package section14;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EX14_08 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        try {
            int[] cards = { 1, 2, 3 };
            System.out.print("몇 번째 카드를 뽑을까요? 입력 >>> ");
            int cardIndex = scan.nextInt();
            System.out.println("뽑은 카드 번호: " + cards[cardIndex]);

            // catch (Exception e) {
            // System.out.println("알 수 없는 예외 발생"); > 체크 예외
        } catch (InputMismatchException e) {
            System.out.println("숫자만 입력 가능");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("해당 번호의 카드가 존재하지 않습니다. ");
        } catch (Exception e) {
            System.out.println("알 수 없는 예외 발생");
            // 예외 여부와 상관 없이 반드시 실행
        } finally {
            scan.close();
            System.out.println("프로그램 종료... ");
        }

    }
}
