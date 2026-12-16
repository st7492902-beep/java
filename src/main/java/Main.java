import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        try {
            System.out.print("Введіть перше число: ");
            double num1 = scanner.nextDouble();

            System.out.print("Введіть друге число: ");
            double num2 = scanner.nextDouble();

            System.out.print("Введіть операцію (+, -, *, /, sqrt): ");
            String operation = scanner.next();

            double result = switch (operation) {
                case "+" -> calculator.add(num1, num2);
                case "-" -> calculator.subtract(num1, num2);
                case "*" -> calculator.multiply(num1, num2);
                case "/" -> calculator.divide(num1, num2);
                case "sqrt" -> calculator.sqrt(num1);
                default -> throw new InvalidInputException("Невідома операція: " + operation);
            };

            System.out.println("Результат: " + result);

        } catch (InputMismatchException e) {
            System.out.println("Помилка вводу: очікувалося числове значення.");
        } catch (ArithmeticException e) {
            System.out.println("Арифметична помилка: " + e.getMessage());
        } catch (InvalidInputException e) {
            System.out.println("Помилка некоректних даних: " + e.getMessage());
        } finally {
            System.out.println("Обробку запиту завершено.");
            scanner.close();
        }
    }
}
