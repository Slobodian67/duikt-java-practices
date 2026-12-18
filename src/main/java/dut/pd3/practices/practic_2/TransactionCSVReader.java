package dut.pd3.practices.practic_2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public abstract class TransactionCSVReader {

    public static List<Transaction> readTransactions(String filePath) {
        List<Transaction> transactions = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(URI.create(filePath).toURL().openStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                Transaction transaction = parseLine(line);
                if (transaction != null) {
                    transactions.add(transaction);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return transactions;
    }

    public static Transaction parseLine(String line) {
        if (line == null || line.isBlank() || line.startsWith("Дата")) {
            return null;
        }
        String[] values = line.split(",");
        if (values.length < 3) {
            return null;
        }
        return new Transaction(values[0].trim(), Double.parseDouble(values[1].trim()), values[2].trim());
    }
}
