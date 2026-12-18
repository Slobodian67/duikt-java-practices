package dut.pd3.practices.practic_2;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";

        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);

        double totalBalance = TransactionAnalyzer.calculateTotalBalance(transactions);
        TransactionReportGenerator.printBalanceReport(totalBalance);

        String monthYear = "01-2024";
        int transactionsCount = TransactionAnalyzer.countTransactionsByMonth(transactions, monthYear);
        TransactionReportGenerator.printTransactionsCountByMonth(monthYear, transactionsCount);

        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);
        TransactionReportGenerator.printTopExpensesReport(topExpenses);

        LocalDate start = LocalDate.of(2023, 12, 1);
        LocalDate end = LocalDate.of(2024, 1, 31);
        Optional<Transaction> maxExp = TransactionAnalyzer.findMaxExpenseInPeriod(transactions, start, end);
        Optional<Transaction> minExp = TransactionAnalyzer.findMinExpenseInPeriod(transactions, start, end);
        TransactionReportGenerator.printMinMaxExpensesInPeriod("01.12.2023 - 31.01.2024", maxExp, minExp);

        Map<String, Double> byCategory = TransactionAnalyzer.calculateExpensesByCategory(transactions);
        TransactionReportGenerator.printExpensesChart("Сумарні витрати по категоріях", byCategory, 1000);

        Map<String, Double> byMonth = TransactionAnalyzer.calculateExpensesByMonth(transactions);
        TransactionReportGenerator.printExpensesChart("Сумарні витрати по місяцях", byMonth, 1000);
    }
}
