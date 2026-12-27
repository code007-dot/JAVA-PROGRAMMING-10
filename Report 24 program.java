public class Calculator {
    double add(double a, double b) {
        return a + b;
    }

    double subtract(double a, double b) {
        return a - b;
    }

    double multiply(double a, double b) {
        return a * b;
    }

    double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero.");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        double x = 20, y = 4;

        System.out.println("Addition       : " + calc.add(x, y));
        System.out.println("Subtraction    : " + calc.subtract(x, y));
        System.out.println("Multiplication : " + calc.multiply(x, y));
        System.out.println("Division       : " + calc.divide(x, y));
    }
}
