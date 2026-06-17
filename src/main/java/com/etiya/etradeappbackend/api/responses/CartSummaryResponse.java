package com.etiya.etradeappbackend.api.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * CartSummaryResponse - Sepet özeti yanıt
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartSummaryResponse {

    @JsonProperty("subtotal")
    private Double subtotal;

    @JsonProperty("tax")
    private Double tax;

    @JsonProperty("discount")
    private Double discount;

    @JsonProperty("total")
    private Double total;

    @JsonProperty("itemCount")
    private Integer itemCount;
}
