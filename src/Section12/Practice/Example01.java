package Section12.Practice;

interface USB {
    void connector();

}

class Sprinter implements USB {
    public void connector() {
        System.out.println("삼성 프린터가 컴퓨터에 연결됨");
    }

}

class Lprinter  implements USB {
    public void connector() {
        System.out.println("LG 프린터가 컴퓨터에 연결됨");
    }

}

public class Example01 {

}
