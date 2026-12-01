package com.example.ordermanagement.diagonistics;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component 
public class PessimisticLockRunner implements CommandLineRunner {
    private  final PessimisticLockWorker pessimisticLockWorker;

    public PessimisticLockRunner(PessimisticLockWorker pessimisticLockWorker) {
        this.pessimisticLockWorker = pessimisticLockWorker;
    }

    @Override 
    public void run(String...args) throws Exception {
        Long productId = 76L;
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        try {
            Future<?> transactionA = executorService.submit(
                () -> pessimisticLockWorker.acquireLock(productId, "Transaction A",4, true)
            );

            Thread.sleep(1000);

            Future<?> transactionB = executorService.submit(
                () -> pessimisticLockWorker.acquireLock(productId, "Transaction B", 0, false)
            );

            try {
                transactionA.get();
            } catch (ExecutionException e) {
                System.out.println("Runner caught expected failure from Transaction A: " + e.getCause().getMessage());
            }

            transactionB.get();
        } finally {
            executorService.shutdown();
        }
    }
}
