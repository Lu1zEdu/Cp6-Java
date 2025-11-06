package com.fiap.marketplace.Cp6_Java.catalog.controller;

import com.fiap.marketplace.Cp6_Java.catalog.dto.AdCreateDTO;
import com.fiap.marketplace.Cp6_Java.catalog.service.CatalogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/store/ads")
public class AdStoreController {

    private final CatalogService catalogService;

    public AdStoreController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping("/new")
    public String showCreateAdForm(Model model) {
        model.addAttribute("ad", new AdCreateDTO());
        model.addAttribute("products", catalogService.getAllProducts());

        model.addAttribute("lojaUserId", 2L);

        return "store/ad-form";
    }

    @PostMapping("/save")
    public String saveAd(@ModelAttribute("ad") AdCreateDTO adDTO) {
        try {
            catalogService.createAd(adDTO);
        } catch (Exception e) {
            return "redirect:/store/ads/new?error=" + e.getMessage();
        }
        return "redirect:/marketplace";
    }
}