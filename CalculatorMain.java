// File name: CalculatorMain.java
class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int square(int a) {
        return a * a;
    }
}

public class CalculatorMain {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Expression 1: (3*4 + 5*7)^2
        int part1 = calc.add(calc.multiply(3, 4), calc.multiply(5, 7));
        int result1 = calc.square(part1);

        // Expression 2: (4 + 7)^2 + (8 + 3)^2
        int a = calc.square(calc.add(4, 7));
        int b = calc.square(calc.add(8, 3));
        int result2 = calc.add(a, b);

        System.out.println("(3*4 + 5*7)^2 = " + result1);
        System.out.println("(4+7)^2 + (8+3)^2 = " + result2);
    }
}

