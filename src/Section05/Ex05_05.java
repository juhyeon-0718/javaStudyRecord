package Section05;

// While문 : 반복횟수 알 수 없을 때 사용 
// ㄴ 구조 : while(조건식){실행코드}
// *조건식 생략 불가능 !! , while (..) 항상 참 -> 무한 반복 
public class Ex05_05 {
    public static void main(String[] args) {
        int sum = 0;
        int num = 1;
        
        while (num <= 10) {
            sum += num;
            System.out.println("num = " + num + ", sum  = " + sum);
            num++;
            
    
        }
    }

}
