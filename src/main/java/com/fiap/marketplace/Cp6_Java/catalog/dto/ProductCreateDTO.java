package com.fiap.marketplace.Cp6_Java.catalog.dto;

import com.fiap.marketplace.Cp6_Java.catalog.enums.CategoryProduct;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductCreateDTO {

    private String name;
    private String description;
    private CategoryProduct category;
}