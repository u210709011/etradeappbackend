package com.etiya.etradeappbackend.api.requests;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateProductRequest {

    @NotBlank(message = "Urun adi bos olamaz")
    private String productName;

    @NotBlank(message = "Urun kodu bos olamaz")
    private String productCode;

    private String description;

    @NotNull(message = "Fiyat bos olamaz")
    @DecimalMin(value = "0.01", message = "Fiyat 0.01'den buyuk olmalidir")
    private Double price;

    private Double discountPrice;
    private String brand;
    private String imageUrl;

    @Min(value = 0, message = "Stok 0 veya pozitif olmalidir")
    private Integer stockQuantity;

    @Min(value = 0, message = "Min stok 0 veya pozitif olmalidir")
    private Integer minStockLevel;

    @NotNull(message = "Kategori ID bos olamaz")
    private Long categoryId;
}
