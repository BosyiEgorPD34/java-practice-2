import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class TransactionReportGenerator {

    private static final double SCALE_UNIT = 1000.0;

    public static void printBalanceReport(double totalBalance) {
        System.out.println("Загальний баланс: " + totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("10 найбільших витрат:");
        for (Transaction expense : topExpenses) {
            System.out.println(expense.getDescription() + ": " + expense.getAmount());
        }
    }

    public static void printPeriodMinMaxExpensesReport(String startDate, String endDate,
                                                       Optional<Transaction> maxExpense,
                                                       Optional<Transaction> minExpense) {
        System.out.println("\nВитрати за період з " + startDate + " по " + endDate + ":");
        System.out.println("Найбільша витрата: " + maxExpense
                .map(t -> t.getDescription() + " (" + t.getAmount() + ", " + t.getDate() + ")")
                .orElse("немає витрат за період"));
        System.out.println("Найменша витрата: " + minExpense
                .map(t -> t.getDescription() + " (" + t.getAmount() + ", " + t.getDate() + ")")
                .orElse("немає витрат за період"));
    }

    public static void printVisualSummaryByCategory(Map<String, Double> expensesByCategory) {
        System.out.println("\nСумарні витрати по категоріях (1 '*' = " + (int) SCALE_UNIT + " грн):");
        for (Map.Entry<String, Double> entry : expensesByCategory.entrySet()) {
            String stars = buildStars(entry.getValue());
            System.out.printf("%-22s | %8.2f грн | %s%n", entry.getKey(), entry.getValue(), stars);
        }
    }

    public static void printVisualSummaryByMonth(Map<String, Double> expensesByMonth) {
        System.out.println("\nСумарні витрати по місяцях (1 '*' = " + (int) SCALE_UNIT + " грн):");
        for (Map.Entry<String, Double> entry : expensesByMonth.entrySet()) {
            String stars = buildStars(entry.getValue());
            System.out.printf("%-10s | %8.2f грн | %s%n", entry.getKey(), entry.getValue(), stars);
        }
    }

    private static String buildStars(double amount) {
        int count = Math.max(1, (int) Math.round(amount / SCALE_UNIT));
        return "*".repeat(count);
    }
}