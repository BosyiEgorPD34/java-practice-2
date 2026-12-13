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

        String startDate = "01-12-2023";
        String endDate = "31-12-2023";
        Optional<Transaction> maxExpense = TransactionAnalyzer.findMaxExpenseInPeriod(transactions, startDate, endDate);
        Optional<Transaction> minExpense = TransactionAnalyzer.findMinExpenseInPeriod(transactions, startDate, endDate);
        TransactionReportGenerator.printPeriodMinMaxExpensesReport(startDate, endDate, maxExpense, minExpense);

        Map<String, Double> byCategory = TransactionAnalyzer.calculateExpensesByCategory(transactions);
        TransactionReportGenerator.printVisualSummaryByCategory(byCategory);

        Map<String, Double> byMonth = TransactionAnalyzer.calculateExpensesByMonth(transactions);
        TransactionReportGenerator.printVisualSummaryByMonth(byMonth);
    }
}