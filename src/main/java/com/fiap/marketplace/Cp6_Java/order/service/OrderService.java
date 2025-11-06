package com.fiap.marketplace.Cp6_Java.order.service;

import com.fiap.marketplace.Cp6_Java.catalog.models.Ad;
import com.fiap.marketplace.Cp6_Java.catalog.service.CatalogService;
import com.fiap.marketplace.Cp6_Java.order.dto.OrderCreateDTO;
import com.fiap.marketplace.Cp6_Java.order.dto.OrderResponseDTO;
import com.fiap.marketplace.Cp6_Java.order.models.Order;
import com.fiap.marketplace.Cp6_Java.order.repositories.OrderRepository;
import com.fiap.marketplace.Cp6_Java.user.models.User;
import com.fiap.marketplace.Cp6_Java.user.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserService userService;
    private final CatalogService catalogService;

    public OrderService(OrderRepository orderRepository, UserService userService, CatalogService catalogService) {
        this.orderRepository = orderRepository;
        this.userService = userService;
        this.catalogService = catalogService;
    }

    @Transactional
    public OrderResponseDTO createOrder(OrderCreateDTO dto) {
        User buyer = userService.findUserEntityById(dto.getBuyerId());
        Ad ad = catalogService.findAdEntityById(dto.getAdId());

        if (dto.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero.");
        }
        if (dto.getQuantity() > ad.getStockQuantity()) {
            throw new IllegalArgumentException("Estoque insuficiente. Disponível: " + ad.getStockQuantity());
        }

        BigDecimal totalPrice = ad.getPrice().multiply(new BigDecimal(dto.getQuantity()));

        ad.setStockQuantity(ad.getStockQuantity() - dto.getQuantity());

        Order newOrder = new Order();
        newOrder.setBuyer(buyer);
        newOrder.setAd(ad);
        newOrder.setQuantity(dto.getQuantity());
        newOrder.setTotalPrice(totalPrice);

        Order savedOrder = orderRepository.save(newOrder);

        return new OrderResponseDTO(savedOrder);
    }

    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getOrdersByBuyerId(Long buyerId) {
        return orderRepository.findByBuyerId(buyerId)
                .stream()
                .map(OrderResponseDTO::new)
                .collect(Collectors.toList());
    }
}