package com.etiya.etradeappbackend.api.controllers;

import com.etiya.etradeappbackend.api.requests.CreateProductRequest;
import com.etiya.etradeappbackend.api.requests.UpdateProductRequest;
import com.etiya.etradeappbackend.api.responses.BaseResponse;
import com.etiya.etradeappbackend.api.responses.ProductResponse;
import com.etiya.etradeappbackend.business.abstracts.IProductService;
import com.etiya.etradeappbackend.entities.Category;
import com.etiya.etradeappbackend.entities.Product;
import com.etiya.etradeappbackend.exceptions.ResourceNotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ProductsController - Ürün API endpoints
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Tag(name = "Product Management", description = "Ürün yönetimi API'sı")
public class ProductsController {

    private final IProductService productService;

    @PostMapping
    @Operation(summary = "Yeni ürün oluştur")
    public ResponseEntity<BaseResponse<ProductResponse>> create(
            @Valid @RequestBody CreateProductRequest request) {

        Product product = Product.builder()
                .productName(request.getProductName())
                .productCode(request.getProductCode())
                .description(request.getDescription())
                .price(request.getPrice())
                .discountPrice(request.getDiscountPrice())
                .brand(request.getBrand())
                .imageUrl(request.getImageUrl())
                .stockQuantity(request.getStockQuantity())
                .minStockLevel(request.getMinStockLevel())
                .category(Category.builder().categoryId(request.getCategoryId()).build())
                .build();

        Product savedProduct = productService.create(product);
        ProductResponse response = ProductResponse.fromEntity(savedProduct);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(BaseResponse.success(response, "Ürün başarıyla oluşturuldu", 201));
    }

    @GetMapping("/{productId}")
    @Operation(summary = "Ürün bilgisini getir")
    public ResponseEntity<BaseResponse<ProductResponse>> getById(
            @PathVariable Long productId) {

        Product product = productService.getById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Urun bulunamadi: " + productId));

        productService.incrementViewCount(productId);
        ProductResponse response = ProductResponse.fromEntity(product);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Ürün başarıyla getirildi", 200));
    }

    @PutMapping("/{productId}")
    @Operation(summary = "Ürünü güncelle")
    public ResponseEntity<BaseResponse<ProductResponse>> update(
            @PathVariable Long productId,
            @Valid @RequestBody UpdateProductRequest request) {

        Product product = Product.builder()
                .productId(productId)
                .productName(request.getProductName())
                .productCode(request.getProductCode())
                .description(request.getDescription())
                .price(request.getPrice())
                .discountPrice(request.getDiscountPrice())
                .brand(request.getBrand())
                .imageUrl(request.getImageUrl())
                .stockQuantity(request.getStockQuantity())
                .minStockLevel(request.getMinStockLevel())
                .category(Category.builder().categoryId(request.getCategoryId()).build())
                .build();

        Product updatedProduct = productService.update(productId, product);
        ProductResponse response = ProductResponse.fromEntity(updatedProduct);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Ürün başarıyla güncellendi", 200));
    }

    @DeleteMapping("/{productId}")
    @Operation(summary = "Ürünü sil")
    public ResponseEntity<BaseResponse<String>> delete(
            @PathVariable Long productId) {

        productService.delete(productId);

        return ResponseEntity.ok(
                BaseResponse.success("Ürün başarıyla silindi", 200));
    }

    @GetMapping("/search")
    @Operation(summary = "Ürün adıyla ara")
    public ResponseEntity<BaseResponse<List<ProductResponse>>> searchByName(
            @RequestParam String name) {

        var products = productService.searchByName(name, Pageable.unpaged());
        List<ProductResponse> responses = products.getContent().stream()
                .map(ProductResponse::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(
                BaseResponse.success(responses, "Ürünler başarıyla getirildi", 200));
    }

    @GetMapping("/featured")
    @Operation(summary = "Öne çıkan ürünleri getir")
    public ResponseEntity<BaseResponse<List<ProductResponse>>> getFeaturedProducts() {

        List<Product> products = productService.getFeaturedProducts();
        List<ProductResponse> responses = products.stream()
                .map(ProductResponse::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(
                BaseResponse.success(responses, "Öne çıkan ürünler başarıyla getirildi", 200));
    }

    @GetMapping("/low-stock")
    @Operation(summary = "Düşük stok ürünleri getir")
    public ResponseEntity<BaseResponse<List<ProductResponse>>> getLowStockProducts() {

        List<Product> products = productService.getLowStockProducts();
        List<ProductResponse> responses = products.stream()
                .map(ProductResponse::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(
                BaseResponse.success(responses, "Düşük stok ürünleri başarıyla getirildi", 200));
    }

    @GetMapping("/category/{categoryId}")
    @Operation(summary = "Kategoriye göre ürünleri getir")
    public ResponseEntity<BaseResponse<List<ProductResponse>>> getByCategory(
            @PathVariable Long categoryId) {

        var products = productService.getProductsByCategory(categoryId, Pageable.unpaged());
        List<ProductResponse> responses = products.getContent().stream()
                .map(ProductResponse::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(
                BaseResponse.success(responses, "Ürünler başarıyla getirildi", 200));
    }
}
