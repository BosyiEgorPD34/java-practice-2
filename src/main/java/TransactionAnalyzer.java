import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public abstract class TransactionAnalyzer {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter MONTH_YEAR_FORMATTER = DateTimeFormatter.ofPattern("MM-yyyy");

    public static double calculateTotalBalance(List<Transaction> transactions) {
        double balance = 0;
        for (Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }
        return balance;
    }

    public static int countTransactionsByMonth(List<Transaction> transactions, String monthYear) {
        int count = 0;
        for (Transaction transaction : transactions) {
            LocalDate date = LocalDate.parse(transaction.getDate(), DATE_FORMATTER);
            String transactionMonthYear = date.format(MONTH_YEAR_FORMATTER);
            if (transactionMonthYear.equals(monthYear)) {
                count++;
            }
        }
        return count;
    }

    public static List<Transaction> findTopExpenses(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .sorted(Comparator.comparing(Transaction::getAmount))
                .limit(10)
                .collect(Collectors.toList());
    }

    // Самостійна робота: найбільша і найменша витрата за вказаний період (дати у форматі "dd-MM-yyyy")
    public static Optional<Transaction> findMaxExpenseInPeriod(List<Transaction> transactions, String startDateStr, String endDateStr) {
        LocalDate start = LocalDate.parse(startDateStr, DATE_FORMATTER);
        LocalDate end = LocalDate.parse(endDateStr, DATE_FORMATTER);

        // Найбільша за модулем витрата (тобто найбільш від'ємне число, наприклад -3200.0 більше за витратами ніж -200.0)
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> {
                    LocalDate d = LocalDate.parse(t.getDate(), DATE_FORMATTER);
                    return !d.isBefore(start) && !d.isAfter(end);
                })
                .min(Comparator.comparing(Transaction::getAmount));
    }

    public static Optional<Transaction> findMinExpenseInPeriod(List<Transaction> transactions, String startDateStr, String endDateStr) {
        LocalDate start = LocalDate.parse(startDateStr, DATE_FORMATTER);
        LocalDate end = LocalDate.parse(endDateStr, DATE_FORMATTER);

        // Найменша за модулем витрата (ближча до 0 серед від'ємних, наприклад -120.0)
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> {
                    LocalDate d = LocalDate.parse(t.getDate(), DATE_FORMATTER);
                    return !d.isBefore(start) && !d.isAfter(end);
                })
                .max(Comparator.comparing(Transaction::getAmount));
    }

    // Самостійна робота: сумарні витрати (додатні числа для зручності звіту) по категоріях
    public static Map<String, Double> calculateExpensesByCategory(List<Transaction> transactions) {
        Map<String, Double> expensesByCategory = new LinkedHashMap<>();
        for (Transaction t : transactions) {
            if (t.getAmount() < 0) {
                double expense = Math.abs(t.getAmount());
                expensesByCategory.merge(t.getDescription(), expense, Double::sum);
            }
        }
        return expensesByCategory;
    }

    // Самостійна робота: сумарні витрати по місяцях ("MM-yyyy")
    public static Map<String, Double> calculateExpensesByMonth(List<Transaction> transactions) {
        Map<String, Double> expensesByMonth = new TreeMap<>();
        for (Transaction t : transactions) {
            if (t.getAmount() < 0) {
                LocalDate date = LocalDate.parse(t.getDate(), DATE_FORMATTER);
                String monthYear = date.format(MONTH_YEAR_FORMATTER);
                double expense = Math.abs(t.getAmount());
                expensesByMonth.merge(monthYear, expense, Double::sum);
            }
        }
        return expensesByMonth;
    }
}