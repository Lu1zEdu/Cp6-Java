package com.fiap.marketplace.Cp6_Java.order.controller;

import com.fiap.marketplace.Cp6_Java.order.dto.OrderCreateDTO;
import com.fiap.marketplace.Cp6_Java.order.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/buy")
    public String createOrder(@ModelAttribute OrderCreateDTO orderDTO, RedirectAttributes redirectAttributes) {
        try {
            orderService.createOrder(orderDTO);
            redirectAttributes.addFlashAttribute("successMessage", "Pedido realizado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Erro ao processar pedido: " + e.getMessage());
            return "redirect:/marketplace/ad/" + orderDTO.getAdId();
        }

        return "redirect:/order/my-orders/" + orderDTO.getBuyerId();
    }

    @GetMapping("/my-orders/{buyerId}")
    public String listMyOrders(@PathVariable Long buyerId, Model model) {
        model.addAttribute("orders", orderService.getOrdersByBuyerId(buyerId));
        return "order/order-list"; // Retorna order/order-list.html
    }
}