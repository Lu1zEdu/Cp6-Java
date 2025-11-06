package com.fiap.marketplace.Cp6_Java.catalog.service;

import com.fiap.marketplace.Cp6_Java.catalog.dto.*;
import com.fiap.marketplace.Cp6_Java.catalog.models.Ad;
import com.fiap.marketplace.Cp6_Java.catalog.models.Product;
import com.fiap.marketplace.Cp6_Java.catalog.repositories.AdRepository;
import com.fiap.marketplace.Cp6_Java.catalog.repositories.ProductRepository;
import com.fiap.marketplace.Cp6_Java.user.enums.UserRole;
import com.fiap.marketplace.Cp6_Java.user.models.User;
import com.fiap.marketplace.Cp6_Java.user.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CatalogService {

    private final ProductRepository productRepository;
    private final AdRepository adRepository;
    private final UserService userService;

    public CatalogService(ProductRepository productRepository, AdRepository adRepository, UserService userService) {
        this.productRepository = productRepository;
        this.adRepository = adRepository;
        this.userService = userService;
    }


    @Transactional
    public ProductResponseDTO createProduct(ProductCreateDTO dto) {
        Product newProduct = new Product();
        newProduct.setName(dto.getName());
        newProduct.setDescription(dto.getDescription());
        newProduct.setCategory(dto.getCategory());

        Product savedProduct = productRepository.save(newProduct);
        return new ProductResponseDTO(savedProduct);
    }

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(ProductResponseDTO::new)
                .collect(Collectors.toList());
    }


    @Transactional
    public AdResponseDTO createAd(AdCreateDTO dto) {
        Product product = findProductEntityById(dto.getProductId());
        User store = userService.findUserEntityById(dto.getStoreId());

        if (store.getRole() != UserRole.LOJA) {
            throw new IllegalArgumentException("Usuário não é uma LOJA. Apenas LOJAs podem criar anúncios.");
        }

        Ad newAd = new Ad();
        newAd.setProduct(product);
        newAd.setStore(store);
        newAd.setPrice(dto.getPrice());
        newAd.setStockQuantity(dto.getStockQuantity());

        Ad savedAd = adRepository.save(newAd);
        return new AdResponseDTO(savedAd);
    }

    @Transactional(readOnly = true)
    public List<AdResponseDTO> getAllAds() {
        return adRepository.findAll()
                .stream()
                .map(AdResponseDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public AdResponseDTO getAdById(Long id) {
        Ad ad = findAdEntityById(id);
        return new AdResponseDTO(ad);
    }


    @Transactional(readOnly = true)
    public Product findProductEntityById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado com ID: " + id));
    }

    @Transactional(readOnly = true)
    public Ad findAdEntityById(Long id) {
        return adRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Anúncio não encontrado com ID: " + id));
    }
}