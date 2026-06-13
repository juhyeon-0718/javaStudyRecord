package section10.Ex10_09;

public class Samsung extends Computer{
     void powerOn() {
        // 메서드 overriding: 상속받은 메서드를 변경해서 다시 구현하는 것 
        // System.out.println("삑- 컴퓨터가 켜졌습니다. ");
        super.powerOn(); //부모클래스 메서드 호출 
        System.out.println("사랑해요 삼송");
    }

    // void powerOff() {
    //     System.out.println("컴퓨터가 종료됩니다. ");
    // }
    
}
