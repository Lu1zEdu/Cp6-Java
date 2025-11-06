package com.fiap.marketplace.Cp6_Java.catalog.dto;

import com.fiap.marketplace.Cp6_Java.catalog.models.Ad;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class AdResponseDTO {

    private Long id;
    private BigDecimal price;
    private int stockQuantity;

    private Long productId;
    private String productName;
    private String productCategory;

    private Long storeId;
    private String storeName;

    public AdResponseDTO(Ad ad) {
        this.id = ad.getId();
        this.price = ad.getPrice();
        this.stockQuantity = ad.getStockQuantity();

        if (ad.getProduct() != null) {
            this.productId = ad.getProduct().getId();
            this.productName = ad.getProduct().getName();
            this.productCategory = ad.getProduct().getCategory().name();
        }

        if (ad.getStore() != null) {
            this.storeId = ad.getStore().getId();
            this.storeName = ad.getStore().getName();
        }
    }
}