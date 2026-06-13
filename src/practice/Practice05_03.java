package practice;

public class Practice05_03 {
    public static void main(String[] args) {
        for (int i = 0, sum = 0; i <= 100; i++) {
            sum = sum + i;
            System.out.println("i = " + i + ", sum = " + sum);
            if (i % 2 == 1) {
                continue;
            }
        }
    }
    
}
