package com.etiya.etradeappbackend.api.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.etiya.etradeappbackend.entities.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * ProductResponse - Ürün yanıt
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponse {

    @JsonProperty("productId")
    private Long productId;

    @JsonProperty("productName")
    private String productName;

    @JsonProperty("productCode")
    private String productCode;

    @JsonProperty("description")
    private String description;

    @JsonProperty("categoryId")
    private Long categoryId;

    @JsonProperty("categoryName")
    private String categoryName;

    @JsonProperty("price")
    private Double price;

    @JsonProperty("discountPrice")
    private Double discountPrice;

    @JsonProperty("brand")
    private String brand;

    @JsonProperty("imageUrl")
    private String imageUrl;

    @JsonProperty("stockQuantity")
    private Integer stockQuantity;

    @JsonProperty("minStockLevel")
    private Integer minStockLevel;

    @JsonProperty("rating")
    private Double rating;

    @JsonProperty("reviewCount")
    private Integer reviewCount;

    @JsonProperty("viewCount")
    private Integer viewCount;

    @JsonProperty("isFeatured")
    private Boolean isFeatured;

    @JsonProperty("isActive")
    private Boolean isActive;

    @JsonProperty("createdDate")
    private LocalDateTime createdDate;

    public static ProductResponse fromEntity(Product product) {
        return ProductResponse.builder()
                .productId(product.getProductId())
                .productName(product.getProductName())
                .productCode(product.getProductCode())
                .description(product.getDescription())
                .categoryId(product.getCategory().getCategoryId())
                .categoryName(product.getCategory().getCategoryName())
                .price(product.getPrice())
                .discountPrice(product.getDiscountPrice())
                .brand(product.getBrand())
                .imageUrl(product.getImageUrl())
                .stockQuantity(product.getStockQuantity())
                .minStockLevel(product.getMinStockLevel())
                .rating(product.getRating())
                .reviewCount(product.getReviewCount())
                .viewCount(product.getViewCount())
                .isFeatured(product.getIsFeatured())
                .isActive(product.getIsActive())
                .createdDate(product.getCreatedDate())
                .build();
    }
}
