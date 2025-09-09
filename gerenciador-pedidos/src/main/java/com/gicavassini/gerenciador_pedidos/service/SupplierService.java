package com.gicavassini.gerenciador_pedidos.service;

import com.gicavassini.gerenciador_pedidos.model.Supplier;
import com.gicavassini.gerenciador_pedidos.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {
    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository){
        this.supplierRepository = supplierRepository;
    }

    public List<Supplier> findAll(){
        return supplierRepository.findAll();
    }

    public Optional<Supplier> findById(Long id){
        return supplierRepository.findById(id);
    }

    public Supplier save(Supplier supplier){
        return supplierRepository.save(supplier);
    }

    public void delete(Long id){
        supplierRepository.deleteById(id);
    }
}
