package finance.service;

import finance.model.Transaction;
import finance.model.TransactionType;
import finance.repository.TransactionRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public void registerIncome(String description, double amount, String category) {
        repository.createTransaction(new Transaction(
                UUID.randomUUID(),
                description,
                amount,
                TransactionType.INCOME,
                LocalDate.now(),
                category
        ));
    }

    public void registerExpense(String description, double amount, String category) {
        repository.createTransaction(new Transaction(
                UUID.randomUUID(),
                description,
                amount,
                TransactionType.EXPENSE,
                LocalDate.now(),
                category
        ));
    }

    public List<Transaction> getAllTransactions() {
        return repository.findAllTransactions();
    }

    public List<Transaction> getTransactionFiltered(TransactionType type, String category, LocalDate startPeriod, LocalDate endPeriod) {
        return repository.findAllTransactionFiltered(
                t -> t.getType().equals(type),
                t -> t.getCategory().equals(category),
                t -> t.getDate().isBefore(endPeriod) && t.getDate().isAfter(startPeriod)
        );
    }

    public Transaction getTransactionById(UUID id) {
        return repository.findTransactionById(id);
    }

    public void removeTransactionById(UUID id) {
        repository.deleteTransaction(repository.findTransactionById(id));
    }

    public double getBalance() {
        List<Transaction> transactions = repository.findAllTransactions();
        double total = 0;
        for (Transaction transaction : transactions) {
            if (transaction.getType().equals(TransactionType.INCOME)) {
                total += transaction.getAmount();
            } else if (transaction.getType().equals(TransactionType.EXPENSE)) {
                total -= transaction.getAmount();
            }
        }
        System.out.println(total);
        return total;
    }

}
