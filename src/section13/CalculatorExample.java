package section13;

class Calculator {
    private int val1;
    private int val2;

    Calculator(int val1, int val2) {
        this.val1 = val1;
        this.val2 = val2;

    }

    class Calc {
        int add() {
            return val1 + val2;

        }
    }
}

public class CalculatorExample {
    public static void main(String[] args) {
        Calculator cal = new Calculator(1, 2);
        Calculator.Calc c = cal.new Calc();
        System.out.println(c.add());
    }
}
