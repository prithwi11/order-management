package com.example.ordermanagement.diagonistics;

import java.io.IOException;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import com.example.ordermanagement.order.service.OrderService;
import lombok.RequiredArgsConstructor;

@Component 
@RequiredArgsConstructor 
public class TransactionDiagnosticRunner implements CommandLineRunner {
    private final OrderService orderService;
    private final TransactionExperimentService transactionExperimentService;
    private final InnerTransactionService innerTransactionService;
    private final TransactionRollbackExperimentService transactionRollbackExperimentService;
    private final JdbcTemplate jdbcTemplate;

    @Override 
    public void run(String... args) {
        System.out.println("\n===== TRANSACTION DIAGNOSTICS =====");
        // orderService.inspectTransactionProxy(orderService);
        // orderService.inspectActiveTransaction();
        // transactionExperimentService.outerOperation();
        // innerTransactionService.innerOperation();
        // try {
        //     transactionRollbackExperimentService.testCheckedExceptionRollback();
        // } catch (IOException e) {
        //     System.out.println("Caught expected exception: " + e.getMessage());
        // }

        // Integer rowCount = jdbcTemplate.queryForObject(
        //     "SELECT COUNT(*) FROM transaction_experiment", Integer.class
        // );
        // System.out.println("Rows in transaction_experiment table: " + rowCount);
        
        System.out.println("===================================\n");
    }
}
