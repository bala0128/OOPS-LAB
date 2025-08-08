class Calculator {
    double num1, num2;

    void setNumbers(double a, double b) {
        num1 = a;
        num2 = b;
    }

    double add() {
        return num1 + num2;
    }
    double subtract() {
        return num1 - num2;
    }
    double multiply() {
        return num1 * num2;
    }
    double divide() {
        if (num2 != 0) {
            return num1 / num2;
        } else {
            System.out.println("❌ Cannot divide by zero!");
            return 0;
        }
    }
    void displayResults() {
        System.out.println("➕ Addition       : " + add());
        System.out.println("➖ Subtraction    : " + subtract());
        System.out.println("✖ Multiplication : " + multiply());
        System.out.println("➗ Division       : " + divide());
    }
}
public class SimpleCalculator {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.setNumbers(20, 5); // Example numbers
        calc.displayResults();
    }
}
