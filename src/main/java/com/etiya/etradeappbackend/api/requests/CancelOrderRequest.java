package com.etiya.etradeappbackend.api.requests;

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
public class CancelOrderRequest {

    @NotNull(message = "Musteri ID bos olamaz")
    private Long customerId;

    @NotBlank(message = "Iptal nedeni bos olamaz")
    private String cancellationReason;
}
