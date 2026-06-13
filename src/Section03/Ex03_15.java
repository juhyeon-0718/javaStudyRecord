package Section03;

public class Ex03_15 {
    // 논리연산자 -> boolean 값으로 출력됨
    public static void main(String[] args) {
        // &&: And(논리곱) -> false가 하나라도 있으면 false. 즉, 두 항 모두 true일 때만 true 
        System.out.println(true &&  true); // true
        System.out.println(true &&  false); // flase 
        // System.out.println(false && false); // dead code: 첫 false만 봐도 false이기 때문에 결과도 false
        // System.out.println(false && true); // dead code: 첫 false만 봐도 false 이기 때문에 결과도 false

        System.out.println("---------------------");

        // ||: Or(논리합) -> true가 하나라도 있으면 true, 모두 false면 false 
        //System.out.println(true || true); //  dead code: 첫 true만 봐도 true 이기 때문에 결과도 true
        //System.out.println(true || false); // dead code: 첫 true만 봐도 true 이기 때문에 결과도 true
        System.out.println(false || false); // false 
        System.out.println(false || true); //true 

        System.out.println("---------------------");

         // ^ : XOR(배타적 논리합- Exculsive or) -> 두 항이 다른 값이면 true, 같으면 false 
         System.out.println(true ^ true); // false  
         System.out.println(true ^ false); // true
         System.out.println(false ^ false); //false 
         System.out.println(false ^ true); //true

    }
}
