package com.fiap.marketplace.Cp6_Java.catalog.dto;

import com.fiap.marketplace.Cp6_Java.catalog.enums.CategoryProduct;
import com.fiap.marketplace.Cp6_Java.catalog.models.Product;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductResponseDTO {

    private Long id;
    private String name;
    private String description;
    private CategoryProduct category;

    public ProductResponseDTO(Product product) {
        this.id = product.getId();
        this.name = product.getName();
        this.description = product.getDescription();
        this.category = product.getCategory();
    }
}