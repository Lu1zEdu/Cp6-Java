package com.fiap.marketplace.Cp6_Java.catalog.dto;

import java.math.BigDecimal;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AdCreateDTO {
    private Long productId;
    private Long storeId;
    private BigDecimal price;
    private int stockQuantity;
}