package com.example.ordermanagement.diagonistics;

import javax.sql.DataSource;

import java.sql.Connection;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
public class TransactionExperimentService {

    private final InnerTransactionService innerService;
    private final DataSource dataSource;

    public TransactionExperimentService(InnerTransactionService innerService, DataSource dataSource) {
        this.innerService = innerService;
        this.dataSource = dataSource;
    }

    @Transactional
    public void outerOperation() {
        System.out.println("Executing outer operation: " + TransactionSynchronizationManager.isActualTransactionActive());
        Connection connection = DataSourceUtils.getConnection(dataSource);
        System.out.println("Experiment A : Outer connection: "
        + System.identityHashCode(connection));
        DataSourceUtils.releaseConnection(connection, dataSource);
        innerService.innerOperation();
    }
}

@Service
class InnerTransactionService {
    private final DataSource dataSource;
    public InnerTransactionService(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void innerOperation() {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        System.out.println("Executing inner operation: " + TransactionSynchronizationManager.isActualTransactionActive());
        System.out.println("Inner connection: "
                + System.identityHashCode(connection));

        DataSourceUtils.releaseConnection(connection, dataSource);
    }
}
