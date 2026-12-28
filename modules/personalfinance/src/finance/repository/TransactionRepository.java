package finance.repository;

import finance.model.Transaction;
import finance.misc.Overload;

import java.util.*;
import java.util.function.Predicate;

public class TransactionRepository {

    private final List<Transaction> database;

    public TransactionRepository(List<Transaction> database) {
        this.database = database;
    }

    public void createTransaction(Transaction transaction) {
        database.add(transaction);
    }

    public void deleteTransaction(Transaction transaction) {
        database.remove(transaction);
    }

    public void updateTransaction(Transaction transaction) {
        database.remove(transaction);
        database.add(transaction);
    }

    public Transaction findTransactionById(UUID id) {
        return database
                .stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Transaction> findAllTransactions() {
        return database;
    }

    public List<Transaction> findAllTransactionFiltered(Predicate<Transaction> condition) {
        return database.stream().filter(condition).toList();
    }

    @Overload
    public List<Transaction> findAllTransactionFiltered(Predicate<Transaction> condition1, Predicate<Transaction> condition2) {
        return database.stream().filter(condition1).filter(condition2).toList();
    }

    @Overload
    public List<Transaction> findAllTransactionFiltered(Predicate<Transaction> condition1, Predicate<Transaction> condition2, Predicate<Transaction> condition3) {
        return database.stream().filter(condition1).filter(condition2).filter(condition3).toList();
    }

    public int count() {
        return database.size();
    }

}
