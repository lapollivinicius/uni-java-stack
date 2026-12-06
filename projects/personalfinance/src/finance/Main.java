package finance;

import finance.model.TransactionType;
import finance.repository.TransactionRepository;
import finance.service.ReportService;
import finance.service.TransactionService;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Locale;

public class Main {

    public static void main(String[] args) throws IOException {

        TransactionRepository transactionRepository = new TransactionRepository(new ArrayList<>());
        TransactionService transactionService = new TransactionService(transactionRepository);

        transactionService.registerIncome("Salary", 3000, "SALARY");
        transactionService.registerIncome("Uber", 1718, "EXTRA");

        transactionService.registerExpense("Restaurant", 29, "FOOD");
        transactionService.registerExpense("SuperMarket", 171, "FOOD");
        transactionService.registerExpense("Mc Donald's", 17, "FOOD");
        transactionService.registerExpense("Gas Station", 40, "CAR");
        transactionService.registerExpense("Repair Car", 80, "CAR");

        transactionService.getAllTransactions().forEach(System.out::println);

        transactionService.getTransactionFiltered(TransactionType.EXPENSE, "FOOD", LocalDate.now().minusDays(5), LocalDate.now().plusDays(5)).forEach(System.out::println);

        System.out.println(transactionService.getBalance());

        ReportService reportService = new ReportService(transactionRepository);
        reportService.setLocale("pt", "BR");
        reportService.setDateFormat("yyyy/MM/dd");
        reportService.generateReport();
        reportService.exportTransactions();

    }

}
