import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";

        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }

        double totalBalance = TransactionAnalyzer.calculateTotalBalance(transactions);
        TransactionReportGenerator.printBalanceReport(totalBalance);

        String monthYear = "01-2024";
        int transactionsCount = TransactionAnalyzer.countTransactionsByMonth(transactions, monthYear);
        TransactionReportGenerator.printTransactionsCountByMonth(monthYear, transactionsCount);

        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);
        TransactionReportGenerator.printTopExpensesReport(topExpenses);

        Transaction max = TransactionAnalyzer.findMaxExpenseInPeriod(transactions, "01-12-2023", "31-12-2023");
        Transaction min = TransactionAnalyzer.findMinExpenseInPeriod(transactions, "01-12-2023", "31-12-2023");
        TransactionReportGenerator.printPeriodExpenses(max, min);

        TransactionReportGenerator.printVisualReport("Витрати по категоріях", TransactionAnalyzer.getExpensesByCategory(transactions));
        TransactionReportGenerator.printVisualReport("Витрати по місяцях", TransactionAnalyzer.getExpensesByMonth(transactions));
    }
}
