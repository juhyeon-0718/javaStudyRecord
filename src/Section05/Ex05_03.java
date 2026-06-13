package Section05;

public class Ex05_03 {
    public static void main(String[] args) {
        for(int i = 2; i <= 9; i ++) {
        for(int j = 1; j <= 9; j ++) {
            //System.out.print("2 × " + i + " = " + (2*i) + "\t");
            System.out.printf("%d × %d = %d\t", i, j, i*j);
        }
        System.out.println();
    }  
    }
}
