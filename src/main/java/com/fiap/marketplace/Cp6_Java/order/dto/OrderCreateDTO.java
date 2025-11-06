package com.fiap.marketplace.Cp6_Java.order.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderCreateDTO {
    private Long buyerId;
    private Long adId;
    private int quantity;
}