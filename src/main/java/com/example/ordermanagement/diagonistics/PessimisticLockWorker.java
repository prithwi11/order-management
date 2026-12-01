package com.example.ordermanagement.diagonistics;

import org.springframework.stereotype.Component;

import com.example.ordermanagement.inventory.entity.Inventory;
import com.example.ordermanagement.inventory.exception.InventoryNotFoundException;
import com.example.ordermanagement.inventory.repository.InventoryRepository;

import jakarta.transaction.Transactional;

@Component 
public class PessimisticLockWorker {
    private final InventoryRepository inventoryRepository;

    public PessimisticLockWorker(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Transactional 
    public void acquireLock(Long productId, String transactionName, int reserveQuantity, boolean shouldFail) {
        System.out.println(
            transactionName + " attempting to acquire lock..."
        );

        Inventory inventory = this.inventoryRepository.findByProductForUpdate(productId)
            .orElseThrow(() -> new InventoryNotFoundException("Inventory not found"));
        
        System.out.println(
            transactionName + " acquired lock. Available stock: "
            + inventory.getQuantityAvailable()
        );

        if (reserveQuantity > 0) {
            inventory.setquantityReserve(inventory.getquantityReserve() + reserveQuantity);
            inventoryRepository.saveAndFlush(inventory);

            System.out.println(
                    transactionName + " reserved " + reserveQuantity
                    + " units (uncommitted). New available stock: " + inventory.getQuantityAvailable()
            );
        }

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException();
        }

        if (shouldFail) {
            System.out.println(transactionName + " throwing RuntimeException! Rolling back...");
            throw new RuntimeException(transactionName + " simulated failure after reserving stock");
        }

        System.out.println(
            transactionName + " finishing transaction."
        );
    }

}
