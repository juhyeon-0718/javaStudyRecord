package Section03;

public class Ex03_06 {
       public static void main(String[] args) {
        int x = 1;
        // 후위(postfix) 연산자 
        System.out.println(x++); //1: x가 먼저 출력되고 난 후 ++ 

        //전위(prefix) 연산자 
        System.out.println(++x); //2: ++이 먼저 계산되고 (+1) 2출력 

        //char 타입에서의 증감 연산자
        char y = 'Y';
        System.out.println(y);

        System.out.println(y++);
        System.out.println(y);
       } 
}
