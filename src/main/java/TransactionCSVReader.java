import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public abstract class TransactionCSVReader {

    public static List<Transaction> readTransactions(String filePath) {
        List<Transaction> transactions = new ArrayList<>();
        try {
            URL url = new URL(filePath);
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(url.openStream(), StandardCharsets.UTF_8))) {
                String line;
                boolean isFirstLine = true;
                while ((line = br.readLine()) != null) {
                    if (line.isBlank()) {
                        continue;
                    }
                    if (isFirstLine) {
                        isFirstLine = false;
                        if (line.toLowerCase().contains("дата") || line.toLowerCase().contains("date")) {
                            continue;
                        }
                    }
                    String[] values = line.split(",");
                    if (values.length >= 3) {
                        String date = values[0].trim();
                        double amount = Double.parseDouble(values[1].trim());
                        String description = values[2].trim();
                        transactions.add(new Transaction(date, amount, description));
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
        return transactions;
    }
}