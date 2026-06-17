package com.etiya.etradeappbackend.api.requests;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

/**
 * AddToCartRequest - Sepete ürün ekleme isteği
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddToCartRequest {

    @NotNull(message = "Ürün ID boş olamaz")
    @JsonProperty("productId")
    private Long productId;

    @NotNull(message = "Miktar boş olamaz")
    @Min(value = 1, message = "Miktar 1 veya daha fazla olmalıdır")
    @JsonProperty("quantity")
    private Integer quantity;
}
