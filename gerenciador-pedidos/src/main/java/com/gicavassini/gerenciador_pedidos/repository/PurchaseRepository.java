package com.gicavassini.gerenciador_pedidos.repository;

import com.gicavassini.gerenciador_pedidos.model.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
    List<Purchase> findByProductIdOrderByPurchaseDateDesc(Long productId);
}
