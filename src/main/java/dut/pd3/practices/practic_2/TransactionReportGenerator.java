package dut.pd3.practices.practic_2;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class TransactionReportGenerator {

    public static void printBalanceReport(double totalBalance) {
        System.out.println("Загальний баланс: " + totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("\n10 найбільших витрат:");
        for (Transaction expense : topExpenses) {
            System.out.println(expense.getDescription() + ": " + expense.getAmount());
        }
    }

    public static void printMinMaxExpensesInPeriod(
            String periodLabel, Optional<Transaction> maxExpense, Optional<Transaction> minExpense) {
        System.out.println("\nВитрати за період (" + periodLabel + "):");
        maxExpense.ifPresentOrElse(
                t -> System.out.println("  Найбільша витрата: " + t.getDescription() + " (" + t.getAmount() + ", " + t.getDate() + ")"),
                () -> System.out.println("  Найбільша витрата: немає даних")
        );
        minExpense.ifPresentOrElse(
                t -> System.out.println("  Найменша витрата: " + t.getDescription() + " (" + t.getAmount() + ", " + t.getDate() + ")"),
                () -> System.out.println("  Найменша витрата: немає даних")
        );
    }

    public static void printExpensesChart(String title, Map<String, Double> expenses, double unitAmount) {
        System.out.println("\n" + title + " (1 '*' = " + (int) unitAmount + " грн):");
        for (Map.Entry<String, Double> entry : expenses.entrySet()) {
            int starsCount = Math.max(1, (int) Math.round(entry.getValue() / unitAmount));
            String stars = "*".repeat(starsCount);
            System.out.printf("  %-22s | %8.2f грн | %s%n", entry.getKey(), entry.getValue(), stars);
        }
    }
}
