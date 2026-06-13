package Section12._interface;

public class StarPhone implements Phone {

    int batteryCapacity = 40;
    boolean isOn = false;

    // 인터페이스의 메서드는 접근 제한자가 무조건 publicㅇㅣ기 때문에 오버라이딩 할 때 반드시 public을 붙여야 한다.

    @Override
    public void powerOn() {
        if (batteryCapacity > 30) {
            System.out.println("폰이 켜졌습니다. ");
            isOn = true;
        } else {
            System.out.println("배터리가 부족합니다. ");
        }
    }

    @Override
    public void powerOff() {
        System.out.println("폰이 꺼졌습니다. ");
        isOn = false;
    }

    @Override
    public boolean isOn() {
        if (isOn) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void watchUtube() {
        if (batteryCapacity > 10) {
            System.out.println("---유투브 시청 중---");
            batteryCapacity -= 10;
            System.out.println("잔여 배터리: " + batteryCapacity);
        } else {
            System.out.println("배터리가 부족합니다. ");
            powerOff();
        }
    }

    @Override
    public void charge() {
        if (batteryCapacity < MAX_BAYYERY_CAPACITY) {
            System.out.println("충전 중");
            batteryCapacity += 5;
            System.out.println("잔여 배터리:  " + batteryCapacity);
        } else {
            System.out.println("충전할 필요가 없습니다. .");
            System.out.println("잔여배터리: " + batteryCapacity);
        }
    }
}
