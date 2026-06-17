package com.etiya.etradeappbackend.api.requests;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.DecimalMin;

/**
 * CreateProductRequest - Ürün oluşturma isteği
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateProductRequest {

    @NotBlank(message = "Ürün adı boş olamaz")
    @JsonProperty("productName")
    private String productName;

    @NotBlank(message = "Ürün kodu boş olamaz")
    @JsonProperty("productCode")
    private String productCode;

    @JsonProperty("description")
    private String description;

    @NotNull(message = "Kategori ID boş olamaz")
    @JsonProperty("categoryId")
    private Long categoryId;

    @NotNull(message = "Fiyat boş olamaz")
    @DecimalMin(value = "0.01", message = "Fiyat 0.01'den büyük olmalıdır")
    @JsonProperty("price")
    private Double price;

    @JsonProperty("discountPrice")
    private Double discountPrice;

    @JsonProperty("brand")
    private String brand;

    @JsonProperty("imageUrl")
    private String imageUrl;

    @JsonProperty("stockQuantity")
    @Min(value = 0, message = "Stok 0 veya pozitif olmalıdır")
    @Builder.Default
    private Integer stockQuantity = 0;

    @JsonProperty("minStockLevel")
    @Min(value = 0, message = "Min stok 0 veya pozitif olmalıdır")
    @Builder.Default
    private Integer minStockLevel = 0;
}
