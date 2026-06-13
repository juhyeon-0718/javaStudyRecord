package Section12._interface;

public class ApplePhone implements Phone {

    int batteryCapacity = 40;
    boolean isOn = false;

    // 인터페이스의 메서드는 접근 제한자가 무조건 publicㅇㅣ기 때문에 오버라이딩 할 때 반드시 public을 붙여야 한다.

    @Override
    public void powerOn() {
        if (batteryCapacity > 30) {
            System.out.println("Power On!");
            isOn = true;
        } else {
            System.out.println("Low Battery...");
        }
    }

    @Override
    public void powerOff() {
        System.out.println("Power off!");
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
            System.out.println("------- watching Utube-------");
            batteryCapacity -= 10;
            System.out.println("battery is..." + batteryCapacity);
        } else {
            System.out.println("Low battery...");
            powerOff();
        }
    }

    @Override
    public void charge() {
        if (batteryCapacity < MAX_BAYYERY_CAPACITY) {
            System.out.println("--- charging ---");
            batteryCapacity += 5;
            System.out.println("Charged ... " + batteryCapacity);
        } else {
            System.out.println("You dont; have to charge ...");
            System.out.println("It's enough ..." + batteryCapacity);
        }
    }
}
