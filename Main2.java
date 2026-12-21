import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

        return transactions.stream().collect(Collectors.groupingBy(Transaction::getCategory)).entrySet().stream()
                .filter(e -> e.getValue()
                        .stream().filter(t -> t.getTimeStamp().isAfter(LocalDateTime.now().minusDays(30))).count() >= 3)
                .collect(Collectors.toMap(Map.Entry::getKey, e -> medianTransaction(e.getValue())));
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
