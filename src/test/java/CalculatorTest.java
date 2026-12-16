import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.util.InputMismatchException;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10.0, 0.0));
    }

    @Test
    public void testInvalidInputDataStringInsteadOfNumber() {
        String simulatedUserInput = "текст\n";
        Scanner scanner = new Scanner(new ByteArrayInputStream(simulatedUserInput.getBytes()));

        assertThrows(InputMismatchException.class, scanner::nextDouble);
    }

    @Test
    public void testCustomInvalidInputException() {
        assertThrows(InvalidInputException.class, () -> calculator.sqrt(-9.0));
        assertThrows(InvalidInputException.class, () -> calculator.add(Double.NaN, 5.0));
    }
}
