package com.fiap.marketplace.Cp6_Java.order.dto;

import com.fiap.marketplace.Cp6_Java.order.enums.OrderStatus;
import com.fiap.marketplace.Cp6_Java.order.models.Order;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class OrderResponseDTO {

    private Long id;
    private OrderStatus status;
    private int quantity;
    private BigDecimal totalPrice;
    private LocalDateTime createdAt;

    private String productName;
    private String storeName;

    public OrderResponseDTO(Order order) {
        this.id = order.getId();
        this.status = order.getStatus();
        this.quantity = order.getQuantity();
        this.totalPrice = order.getTotalPrice();
        this.createdAt = order.getCreatedAt();

        if (order.getAd() != null) {
            if (order.getAd().getProduct() != null) {
                this.productName = order.getAd().getProduct().getName();
            }
            if (order.getAd().getStore() != null) {
                this.storeName = order.getAd().getStore().getName();
            }
        }
    }
}