import java.util.List;

public abstract class TransactionReportGenerator {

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

    public static void printPeriodExpenses(Transaction max, Transaction min) {
        System.out.println("Найбільша витрата за період: " + max);
        System.out.println("Найменша витрата за період: " + min);
    }

    public static void printVisualReport(String title, java.util.Map<String, Double> data) {
        for (java.util.Map.Entry<String, Double> entry : data.entrySet()) {
            int stars = (int) (entry.getValue() / 1000);
            System.out.println(entry.getKey() + ": " + entry.getValue() + " " + "*".repeat(stars));
        }
    }
}
