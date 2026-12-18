package dut.pd3.practices.practic_2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

class TransactionAnalyzerTest {

    @Test
    public void testCalculateTotalBalance() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("01-01-2023", 100.0, "Дохід"),
                new Transaction("02-01-2023", -50.0, "Витрата"),
                new Transaction("03-01-2023", 150.0, "Дохід")
        );

        double result = TransactionAnalyzer.calculateTotalBalance(transactions);
        Assertions.assertEquals(200.0, result, "Розрахунок загального балансу неправильний");
    }

    @Test
    public void testCountTransactionsByMonth() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("01-02-2023", 50.0, "Дохід"),
                new Transaction("15-02-2023", -20.0, "Витрата"),
                new Transaction("05-03-2023", 100.0, "Дохід")
        );

        int countFeb = TransactionAnalyzer.countTransactionsByMonth(transactions, "02-2023");
        int countMar = TransactionAnalyzer.countTransactionsByMonth(transactions, "03-2023");

        Assertions.assertEquals(2, countFeb, "Кількість транзакцій за лютий неправильна");
        Assertions.assertEquals(1, countMar, "Кількість транзакцій за березень неправильна");
    }

    @Test
    public void testParseCSVLine() {
        String line = "05-12-2023,-450,Сільпо";
        Transaction result = TransactionCSVReader.parseLine(line);

        Assertions.assertNotNull(result);
        Assertions.assertEquals("05-12-2023", result.getDate());
        Assertions.assertEquals(-450.0, result.getAmount());
        Assertions.assertEquals("Сільпо", result.getDescription());
    }

    @Test
    public void testFindTopExpenses() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("01-01-2024", 5000.0, "Зарплата"),
                new Transaction("02-01-2024", -100.0, "Кава"),
                new Transaction("03-01-2024", -3000.0, "Оренда"),
                new Transaction("04-01-2024", -500.0, "Сільпо")
        );

        List<Transaction> top = TransactionAnalyzer.findTopExpenses(transactions);

        Assertions.assertEquals(3, top.size());
        Assertions.assertEquals(-3000.0, top.get(0).getAmount());
        Assertions.assertEquals("Оренда", top.get(0).getDescription());
    }
}
