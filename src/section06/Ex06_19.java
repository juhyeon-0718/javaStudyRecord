package section06;

// 향상된 for문 : 반복 가능 객체에서 사용 가능함 > for(int 변수명 : 반복대상 ) { 실행코드 }
public class Ex06_19 {
    public static void main(String[] args) {
        int[] score = { 90, 91, 92 };
        int sum = 0;

        for (int num : score) {
            sum += num;
        }

        System.out.println("총합: " + sum);
    }

}
