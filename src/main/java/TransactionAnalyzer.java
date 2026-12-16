import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public abstract class TransactionAnalyzer {
    private final static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Метод для розрахунку загального балансу
    public static double calculateTotalBalance(List<Transaction> transactions) {
        double balance = 0;
        for (Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }
        return balance;
    }

    // Тут будуть інші методи для аналізу транзакцій
// Метод для підрахунку транзакцій за конкретний місяць і рік
    public static int countTransactionsByMonth(List<Transaction> transactions, String monthYear) {
        int count = 0;
        for (Transaction transaction : transactions) {
            LocalDate date = LocalDate.parse(transaction.getDate(), dateFormatter);
            String transactionMonthYear = date.format(DateTimeFormatter.ofPattern("MM-yyyy"));
            if (transactionMonthYear.equals(monthYear)) {
                count++;
            }
        }
        return count;
    }

    public static List<Transaction> findTopExpenses(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0) // Вибірка лише витрат (від'ємні значення)
                .sorted(Comparator.comparing(Transaction::getAmount)) // Сортування за сумою
                .limit(10) // Обмеження результату першими 10 записами
                .collect(Collectors.toList()); // Збір результату в список
    }

    public static Transaction findMaxExpenseInPeriod(List<Transaction> transactions, String startDate, String endDate) {
        LocalDate start = LocalDate.parse(startDate, dateFormatter);
        LocalDate end = LocalDate.parse(endDate, dateFormatter);

        Transaction max = null;
        for (Transaction t : transactions) {
            LocalDate date = LocalDate.parse(t.getDate(), dateFormatter);
            if (t.getAmount() < 0 && !date.isBefore(start) && !date.isAfter(end)) {
                if (max == null || t.getAmount() < max.getAmount()) {
                    max = t;
                }
            }
        }
        return max;
    }

    public static Transaction findMinExpenseInPeriod(List<Transaction> transactions, String startDate, String endDate) {
        LocalDate start = LocalDate.parse(startDate, dateFormatter);
        LocalDate end = LocalDate.parse(endDate, dateFormatter);

        Transaction min = null;
        for (Transaction t : transactions) {
            LocalDate date = LocalDate.parse(t.getDate(), dateFormatter);
            if (t.getAmount() < 0 && !date.isBefore(start) && !date.isAfter(end)) {
                if (min == null || t.getAmount() > min.getAmount()) {
                    min = t;
                }
            }
        }
        return min;
    }

    public static Map<String, Double> getExpensesByCategory(List<Transaction> transactions) {
        Map<String, Double> map = new HashMap<>();
        for (Transaction t : transactions) {
            if (t.getAmount() < 0) {
                String category = t.getDescription();
                double amount = Math.abs(t.getAmount());
                if (map.containsKey(category)) {
                    map.put(category, map.get(category) + amount);
                } else {
                    map.put(category, amount);
                }
            }
        }
        return map;
    }

    public static Map<String, Double> getExpensesByMonth(List<Transaction> transactions) {
        Map<String, Double> map = new HashMap<>();
        for (Transaction t : transactions) {
            if (t.getAmount() < 0) {
                LocalDate date = LocalDate.parse(t.getDate(), dateFormatter);
                String month = date.format(DateTimeFormatter.ofPattern("MM-yyyy"));
                double amount = Math.abs(t.getAmount());
                if (map.containsKey(month)) {
                    map.put(month, map.get(month) + amount);
                } else {
                    map.put(month, amount);
                }
            }
        }
        return map;
    }
}
