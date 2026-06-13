package section11;

class Computer {
    void powerOn() {
        System.out.println("삑 컴퓨터가 켜졌습니다.");

    }

    void powerOff() {
        System.out.println("컴퓨터가 종료됩니다. ");
    }
}

class Samsong extends Computer {
    @Override
    void powerOn() {
        super.powerOn();
        System.out.println("💫");
    }
}

class Lz extends Computer {
    @Override
    void powerOn() {
        super.powerOn();
        System.out.println("사랑해요 Lz");
    }
}

class ComputerRoom {
    //Samsong computer1;
    //Samsong computer2;
    Computer computer1;
    Computer computer2;

    void allPowerOn() {
        computer1.powerOn();
        computer2.powerOn();
    }

    void allPowerOff() {
        computer1.powerOff();
        computer2.powerOff();
    }
}

public class Ex11_12 {
    public static void main(String[] args) {
        ComputerRoom computerRoom = new ComputerRoom();
        //computerRoom.computer1 = new Samsong();
        //computerRoom.computer2 = new Samsong();
        computerRoom.computer1 = new Samsong
        ();
        computerRoom.computer2 = new Lz();

        computerRoom.allPowerOn();
        computerRoom.allPowerOff();
    }
}
