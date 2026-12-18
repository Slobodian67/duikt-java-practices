package dut.pd3.practices.practic_3;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void testBasicOperations() {
        Assertions.assertEquals(5.0, calculator.add(2, 3));
        Assertions.assertEquals(1.0, calculator.subtract(4, 3));
        Assertions.assertEquals(12.0, calculator.multiply(3, 4));
        Assertions.assertEquals(2.5, calculator.divide(5, 2));
    }

    @Test
    void testDivideByZero() {
        Assertions.assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }

    @Test
    void testSqrtInvalidInput() {
        Assertions.assertThrows(InvalidInputException.class, () -> calculator.sqrt(-9));
    }

    @Test
    void testSqrtValidInput() throws InvalidInputException {
        Assertions.assertEquals(4.0, calculator.sqrt(16));
    }
}
