package com.ecommerce.productservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.productservice.dto.ProductRequest;
import com.ecommerce.productservice.dto.ProductResponse;
import com.ecommerce.productservice.exception.ProductNotFoundException;
import com.ecommerce.productservice.model.Product;
import com.ecommerce.productservice.model.ProductCategory;
import com.ecommerce.productservice.repository.ProductCategoryRepository;
import com.ecommerce.productservice.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductCategoryRepository productCategoryRepository;

    public ProductResponse createProduct(ProductRequest request) {
        ProductCategory cat = productCategoryRepository
                .findByName(request.categoryName())
                .orElseGet(() -> productCategoryRepository.save(
                        ProductCategory.builder().name(request.categoryName()).build()
                ));

        Product product = Product.builder()
                .name(request.name())
                .price(request.price())
                .stock(request.stock())
                .category(cat)
                .build();

        return toResponse(productRepository.save(product));
    }

    public ProductResponse getProductById(Long id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return toResponse(p);
    }

    // NUEVO: listar todos
    public List<ProductResponse> getAll() {
        return productRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Helper para mapear a DTO (si ya lo tienes, conserva el tuyo)
    private ProductResponse toResponse(Product p) {
        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getPrice(),
                p.getStock(),
                p.getCategory().getName()
        );
    }
}

