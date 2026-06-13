package Section05;

public class Ex05_03_01 {
    public static void main(String[] args) {
        for (int i = 1; i < 3; i++) {
            System.out.println(i + "일차");

            for (int j = 1; j < 4; j++) {
                System.out.println("\t" + j + " 교시");
            }
        }
    }
}
// 변수 알파벳 순서 : i j k m n