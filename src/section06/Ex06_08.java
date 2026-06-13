package section06;
// 배열의 오름 & 내림 차순
// 오름차순: Arrays.sort(배열)
// 내림차순: Arrays.sort(배열, Comparator.reserveOrder())
import java.util.Arrays;
import java.util.Comparator;

public class Ex06_08 {
    public static void main(String[] args) {

        int[] arr = { 3, 2, 4, 5, 1 };
        
        //오름차순 배열 
        Arrays.sort(arr);
        System.out.println("오름차순 정렬: " + Arrays.toString(arr));

        //내림차순 배열 
        Integer [] integerArr = {1, 5, 3, 4, 2};
        Arrays.sort(integerArr, Comparator.reverseOrder());
        System.out.println("내림차순 정렬: "  + Arrays.toString(integerArr));

    }
}
