package section14.Practice;

public class Practice14_01 {
    public static void main(String[] args) {

        int data = 10;
        double result = 0;
        try {
            result = data / 0;

            System.out.println("결과는 " + result);

        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

    }

}
