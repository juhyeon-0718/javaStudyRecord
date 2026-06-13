package section06;

import java.util.Arrays;

public class Ex06_16 {
    public static void main(String[] args) {
        int[][] arr = new int [5][5];

        int count = 1;  
        for (int i = 0; i < 5; i++){
            for (int j = 0; j < 5; j++) {
                arr [i][j]=count++;
            }
        }

        for(int i=0; i < arr.length; i++) {
            System.out.println(Arrays.toString(arr[i]));
        }
    }
}
