package dut.pd3.practices.practic_3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Введіть перше число: ");
            double a = scanner.nextDouble();

            System.out.print("Введіть операцію (+, -, *, /, sqrt): ");
            String operation = scanner.next();

            double result;
            if (operation.equalsIgnoreCase("sqrt")) {
                result = calculator.sqrt(a);
            } else {
                System.out.print("Введіть друге число: ");
                double b = scanner.nextDouble();

                result = switch (operation) {
                    case "+" -> calculator.add(a, b);
                    case "-" -> calculator.subtract(a, b);
                    case "*" -> calculator.multiply(a, b);
                    case "/" -> calculator.divide(a, b);
                    default -> throw new InvalidInputException("Невідома операція: " + operation);
                };
            }

            System.out.println("Результат: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Арифметична помилка: " + e.getMessage());
        } catch (InvalidInputException e) {
            System.out.println("Помилка вхідних даних: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Помилка: потрібно вводити числа, а не текст!");
        } finally {
            System.out.println("Обробку запиту завершено.");
            scanner.close();
        }
    }
}
