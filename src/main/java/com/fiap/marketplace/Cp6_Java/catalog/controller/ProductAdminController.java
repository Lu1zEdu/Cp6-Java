package com.fiap.marketplace.Cp6_Java.catalog.controller;

import com.fiap.marketplace.Cp6_Java.catalog.dto.ProductCreateDTO;
import com.fiap.marketplace.Cp6_Java.catalog.enums.CategoryProduct;
import com.fiap.marketplace.Cp6_Java.catalog.service.CatalogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/products")
public class ProductAdminController {

    private final CatalogService catalogService;

    public ProductAdminController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping("/new")
    public String showCreateProductForm(Model model) {
        model.addAttribute("product", new ProductCreateDTO());
        model.addAttribute("categories", CategoryProduct.values());
        return "admin/product-form";
    }

    @PostMapping("/save")
    public String saveProduct(@ModelAttribute("product") ProductCreateDTO productDTO) {
        catalogService.createProduct(productDTO);
        return "redirect:/admin/products/list";
    }

    @GetMapping("/list")
    public String listProducts(Model model) {
        model.addAttribute("products", catalogService.getAllProducts());
        return "admin/product-list"; // Retorna admin/product-list.html
    }
}