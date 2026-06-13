package section06;

public class Ex06_06 {
    public static void main(String[] args) {

        int[] arr = { 3, 2, 4, 5, 1 };

        int temp = 0;

        for (int i = arr.length - 1; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                if (arr[j] > arr[j+1]) {
                    temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;

                }
            }
        }
        System.out.println("정렬 후 출력: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
