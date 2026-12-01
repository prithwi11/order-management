package com.example.ordermanagement.inventory.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.ordermanagement.inventory.entity.Inventory;

import jakarta.persistence.LockModeType;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    @EntityGraph (attributePaths = "product")
    Optional<Inventory> findById(Long id);
    
    @EntityGraph (attributePaths = "product")
    Optional<Inventory> findByProductId(Long productId);

    boolean existsByProductId(Long productId);
    List<Inventory> findAllByProductIdIn(Collection<Long> productIds);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT i FROM Inventory i WHERE i.product.id = :productId") // Use i.productId if it's a plain Long field
    Optional<Inventory> findByProductForUpdate(@Param("productId") Long productId);
} 