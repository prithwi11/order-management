package com.example.ordermanagement.diagonistics;

import java.io.IOException;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service 
public class TransactionRollbackExperimentService {
    private final JdbcTemplate jdbcTemplate;

    public TransactionRollbackExperimentService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional 
    public void testCheckedExceptionRollback() throws IOException {
        jdbcTemplate.update(
            "INSERT INTO transaction_experiment (description) VALUES (?)",
            "Row inserted before IOException"
        );

        System.out.println("Row inserted. Throwing IOException now...");
        throw new IOException("Simulated checked exception");
    }
}
