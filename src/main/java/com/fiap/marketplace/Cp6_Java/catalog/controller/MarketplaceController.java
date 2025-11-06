package com.fiap.marketplace.Cp6_Java.catalog.controller;

import com.fiap.marketplace.Cp6_Java.catalog.dto.AdResponseDTO;
import com.fiap.marketplace.Cp6_Java.catalog.service.CatalogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/marketplace")
public class MarketplaceController {

    private final CatalogService catalogService;

    public MarketplaceController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    public String viewHomePage(Model model) {
        List<AdResponseDTO> ads = catalogService.getAllAds();
        model.addAttribute("ads", ads);
        return "marketplace/index";
    }

    @GetMapping("/ad/{id}")
    public String viewAdDetails(@PathVariable Long id, Model model) {
        AdResponseDTO ad = catalogService.getAdById(id);
        model.addAttribute("ad", ad);

        model.addAttribute("clienteUserId", 1L);

        return "marketplace/ad-details";
    }
}