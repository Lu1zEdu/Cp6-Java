package com.fiap.marketplace.Cp6_Java.catalog.repositories;

import com.fiap.marketplace.Cp6_Java.catalog.enums.CategoryProduct;
import com.fiap.marketplace.Cp6_Java.catalog.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(CategoryProduct category);
}