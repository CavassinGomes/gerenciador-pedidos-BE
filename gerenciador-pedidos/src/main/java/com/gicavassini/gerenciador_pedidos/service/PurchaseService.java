package com.gicavassini.gerenciador_pedidos.service;

import com.gicavassini.gerenciador_pedidos.model.Product;
import com.gicavassini.gerenciador_pedidos.model.Purchase;
import com.gicavassini.gerenciador_pedidos.repository.ProductRepository;
import com.gicavassini.gerenciador_pedidos.repository.PurchaseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PurchaseService {
    private final PurchaseRepository purchaseRepository;
    private final ProductRepository productRepository;

    public PurchaseService(PurchaseRepository purchaseRepository, ProductRepository productRepository){
        this.purchaseRepository = purchaseRepository;
        this.productRepository = productRepository;
    }

    public List<Purchase> findAll(){
        return purchaseRepository.findAll();
    }

    public Optional<Purchase> findById(Long id){
        return purchaseRepository.findById(id);
    }

    public Purchase save(Purchase purchase){

        purchase.setPurchaseDate(LocalDateTime.now());

        purchase.setSupplierName(purchase.getSupplierName());

        Product product = purchase.getProduct();
        product.setStock(product.getStock() + purchase.getQuantity());

        productRepository.save(product);
        return purchaseRepository.save(purchase);
    }

    public List<BigDecimal> getPriceHistory(Long productId){
        return purchaseRepository.findByProductIdOrderByPurchaseDateDesc(productId)
                .stream()
                .map(Purchase::getUnitPrice)
                .toList();
    }
    public void delete(Long id){
        purchaseRepository.deleteById(id);
    }
}
