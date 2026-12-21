import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main2 {
    public static void main(String[] args) {
/*
Masz listę obiektów Transaction(Category category, BigDecimal amount, LocalDateTime timestamp). Napisz metodę,
która zwróci Map<Category, Transaction>, gdzie kluczem jest kategoria, a wartością transakcja będąca medianą
kwot w tej kategorii (przy parzystej liczbie elementów: ta z wcześniejszym timestampem).
Pomiń kategorie, w których mniej niż 3 transakcje miały miejsce w ciągu ostatnich 30 dni od now().
 */


    }

    private static Map<Category, Transaction> medianByCategory(List<Transaction> transactions){

        Map<Category, List<Transaction>> grouped = new HashMap<>();
        Map<Category, Integer> recentCount = new HashMap<>();

        for (Transaction t : transactions) {
            Category c = t.getCategory();

            if (!grouped.containsKey(c)) {
                grouped.put(c, new ArrayList<>());
                recentCount.put(c, 0);
            }
            grouped.get(c).add(t);

            if (t.getTimeStamp().isAfter(LocalDateTime.now().minusDays(30))) {
                recentCount.put(c, recentCount.get(c) + 1);
            }
        }

        Map<Category, Transaction> result = new HashMap<>();

        for (Map.Entry<Category, List<Transaction>> entry : grouped.entrySet()) {
            Category c = entry.getKey();

            if (recentCount.get(c) < 3) {
                continue;
            }
            result.put(c, medianTransaction(entry.getValue()));
        }

        return result;
    }

    private static Transaction medianTransaction(List<Transaction> transactions){
        List<Transaction> sortedTransactionList = transactions.stream().sorted(Comparator.comparing(Transaction::getAmount)).toList();

        if(sortedTransactionList.size() % 2 == 1){
            return sortedTransactionList.get(sortedTransactionList.size() / 2);
        }

        Transaction first = sortedTransactionList.get(sortedTransactionList.size() / 2 - 1);
        Transaction second = sortedTransactionList.get(sortedTransactionList.size() / 2);

        if(first.getTimeStamp().isBefore(second.getTimeStamp())){
            return first;
        } else {
            return second;
        }

    }


}


class Transaction {
    private final Category category;
    private final BigDecimal amount;
    private final LocalDateTime timeStamp;


    Transaction(Category category, BigDecimal amount, LocalDateTime timeStamp) {
        this.category = category;
        this.amount = amount;
        this.timeStamp = timeStamp;
    }

    public Category getCategory() {
        return category;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}

class Category {
    private final String name;

    Category(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
