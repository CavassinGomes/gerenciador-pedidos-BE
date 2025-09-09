package com.gicavassini.gerenciador_pedidos.repository;

import com.gicavassini.gerenciador_pedidos.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}
