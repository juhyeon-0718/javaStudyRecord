package section06;

import java.util.Arrays;

public class Ex06_14 {
    public static void main(String[] args) {
        int[][] arr1 = { { 1, 2, 3 }, { 4, 5 } };
        int[][] arr2 = Arrays.copyOf(arr1, arr1.length);

        System.out.println(arr1);
        System.out.println(arr2);

        System.out.println(arr1[0]);
        System.out.println(arr2[0]);

        arr2[0][0]=0;

        System.out.println(Arrays.toString(arr1[0]));
        System.out.println(Arrays.toString(arr2[0]));

    }

}
