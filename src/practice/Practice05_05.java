package practice;

public class Practice05_05 {
    public static void main(String[] args) {
        for (int rows = 0; rows < 4; rows++) {
            for (int empty = 0; empty < (4 - rows); empty++) {
                System.out.print(" ");
            }
            for (int star = 0; star < rows + 1; star++) {
                System.out.print("* ");
            }
             System.out.println();
        } 
    } 
}
