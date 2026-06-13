package section13;

public class LocalClassExam {
    private int speed = 10;

    void getUnit(String unitName) {
        String newUnitName = unitName + "님";

        class Unit {
            void move() {
                System.out.println(unitName + "이 " + speed + "속도로 이동합니다. ");
                System.out.println(newUnitName + "이 " + speed + "속도로 이동합니다. ");
            }

        }

        // Unit unit = new Unit();
        // unit.move();
        new Unit().move(); // 한 번만 사용하려면 이렇게 써도 무방함 
    }

    public static void main(String[] args) {
        LocalClassExam local = new LocalClassExam();
        local.getUnit("마린");
    }
}
