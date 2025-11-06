package com.fiap.marketplace.Cp6_Java.catalog.repositories;

import com.fiap.marketplace.Cp6_Java.catalog.models.Ad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdRepository extends JpaRepository<Ad, Long> {
    List<Ad> findByStoreId(Long storeId);
    List<Ad> findByProductId(Long productId);
}