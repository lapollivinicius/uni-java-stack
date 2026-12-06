package finance.service;

import finance.model.Transaction;
import finance.model.TransactionType;
import finance.repository.TransactionRepository;
import finance.utils.FileManager;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ReportService {

    private TransactionRepository repository;
    private Locale locale;
    private DateTimeFormatter dateFormat;
    private Path DATA_SOURCE = Path.of("projects", "personalfinance", "src", "data");

    public ReportService(TransactionRepository repository) {
        this.repository = repository;
    }

    public void setLocale(String language, String country) {
        locale = Locale.of(language, country);
    }

    public void setDateFormat(String datePattern) {
        dateFormat = DateTimeFormatter.ofPattern(datePattern);
    }

    public void generateReport() throws IOException {
        StringBuilder report = new StringBuilder();
        List<Transaction> transactions = repository.findAllTransactions();
        Locale.setDefault(locale);
        ResourceBundle bundle = ResourceBundle.getBundle("Messages");
        report.append(bundle.getString("report_title").toUpperCase() + "\n\n");
        double income = 0.0;
        double expense = 0.0;
        for (Transaction transaction : transactions) {
            if (transaction.getType().equals(TransactionType.INCOME)) {
                income += transaction.getAmount();
            } else if (transaction.getType().equals(TransactionType.EXPENSE)) {
                expense += transaction.getAmount();
            }
        };
        Transaction highest = transactions.stream().max(Comparator.comparing(Transaction::getAmount)).stream().findFirst().orElse(null);
        report.append(String.format("%s: %s \n", bundle.getString("total_expenses"), NumberFormat.getCurrencyInstance(locale).format(expense)));
        report.append(String.format("%s: %s \n", bundle.getString("total_income"), NumberFormat.getCurrencyInstance(locale).format(income)));
        report.append(String.format("%s: %s \n", bundle.getString("balance"), NumberFormat.getCurrencyInstance(locale).format(income-expense)));
        report.append("\n");
        report.append(String.format("%s: %s \n", bundle.getString("transactions"), repository.count()));
        report.append(String.format("%s: %s \n", bundle.getString("highest"), highest.getCategory()));
        report.append(String.format("%s: %s \n", bundle.getString("date"), dateFormat.format(highest.getDate())));
        report.append(String.format("%s: %s \n", bundle.getString("average"), NumberFormat.getCurrencyInstance(locale).format((expense / transactions.stream().filter(t -> t.getType().equals(TransactionType.EXPENSE)).count()))));
        FileManager.saveReport(report.toString(), DATA_SOURCE);
    }

    public void exportTransactions() throws IOException {
        StringBuilder json = new StringBuilder();
        List<Transaction> transactions = repository.findAllTransactions();
        json.append("[");
        for (Transaction transaction : transactions) {
            json.append("{");
            json.append(String.format("\"id\": \"%s\",", transaction.getId().toString()));
            json.append(String.format("\"description\": \"%s\",", transaction.getDescription()));
            json.append(String.format("\"amount\": %f,", transaction.getAmount()));
            json.append(String.format("\"type\": \"%s\",", transaction.getType().toString()));
            json.append(String.format("\"date\": \"%s\",", transaction.getDate().toString()));
            json.append(String.format("\"category\": \"%s\"", transaction.getCategory()));
            json.append("},");
        }
        json.append("]");
        FileManager.saveTransactions(json.toString(), DATA_SOURCE);
    }

}
