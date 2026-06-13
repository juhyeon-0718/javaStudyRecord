package section06;
import java.util.Scanner;

public class Ex06_18 {
    public static void main(String[] args) {
        int[][] lotto = {
            {1, 2, 3, 4, 5, 6},
            {1, 2, 3, 4, 5, 7},
        };

        Scanner scan = new Scanner(System.in);
        

        System.out.print("당첨 숫자 6개를 연속으로 입력해주세요: ");
        String myNum = scan.next();

        for (int i=0; i < lotto.length; i++){
            String lottoNum = "";

            for (int j = 0; j < lotto[i].length; j++) {
                lottoNum += lotto[i][j];
            }

            if (myNum.equals(lottoNum)){
                System.out.println(myNum +"번호 당첨!");
                break; 
            } else {
                System.out.println(myNum + "번호는 당첨되지 못했습니다. ");
            }
        }
        scan.close();
    }
}
