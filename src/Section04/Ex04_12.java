package Section04;

/*  Switch (변수) {case 1 : 값  실행 코드 ; ... break; .... default: 실행코드; }
변수가 값 1과 같을 때 실행됨 -> 하나의 변수 안에 저장되어 있는 값을 다수의 값과 비교해야 할 때 사용 
 주의: 상위에 위치한 case가 선택될 경우 break를 만나기 전까지 하위의 코드 모두 실행 */

public class Ex04_12 {
    public static void main(String[] args) {
        switch (2) { // 소괄호에는 조건식이 아닌 값 대입 
            case 2:
                System.out.println("2번");
                break; // 아래쪽으로 코드 흘러내리지 않음 
            case 1: 
                System.out.println("1번");
                break;
            default: // 일치하는 값이 없을 경우 실행됨 
                System.out.println("없는 숫자");
                break;
        }
    }
}
