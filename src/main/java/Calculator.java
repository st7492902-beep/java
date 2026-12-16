public class Calculator {

    private void validateInput(double... values) {
        for (double value : values) {
            if (Double.isNaN(value) || Double.isInfinite(value)) {
                throw new InvalidInputException("Некоректне числове значення: " + value);
            }
        }
    }

    public double add(double a, double b) {
        validateInput(a, b);
        return a + b;
    }

    public double subtract(double a, double b) {
        validateInput(a, b);
        return a - b;
    }

    public double multiply(double a, double b) {
        validateInput(a, b);
        return a * b;
    }

    public double divide(double a, double b) {
        validateInput(a, b);
        if (b == 0) {
            throw new ArithmeticException("Ділення на нуль неможливе.");
        }
        return a / b;
    }

    public double sqrt(double a) {
        validateInput(a);
        if (a < 0) {
            throw new InvalidInputException("Число для квадратного кореня не може бути меншим за нуль.");
        }
        return Math.sqrt(a);
    }
}
