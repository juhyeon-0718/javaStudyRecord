package section06;
// 배열 선언과 초기값

public class Ex06_03 {
    public static void main(String[] args) {
        // * 한번 정해진 배열의 크기는 변경 불가
        // intArr[1] = 10.5; * 여러 타입의 요소를 하나의 배열에 넣을 수 없음
        
        // int형 배열 초기값 : 0 
        int[] intArr = new int[3];
        System.out.print(intArr[0] + "\t");
        System.out.print(intArr[1] + "\t");
        System.out.print(intArr[2] + "\t");

        System.out.println();
        System.out.println("---------------------");
        System.out.println();

        // double형 배열 초기값: 0.0
        double[] doubleArr = new double[3];
        System.out.print(doubleArr[0] + "\t");
        System.out.print(doubleArr[1] + "\t");
        System.out.print(doubleArr[2] + "\t");

        System.out.println();
        System.out.println("---------------------");
        System.out.println();

        // String형 배열 초기값: null 
        String[] stringArr = new String[3];
        System.out.print(stringArr[0] + "\t");
        System.out.print(stringArr[1] + "\t");
        System.out.print(stringArr[2] + "\t");
    }
}
