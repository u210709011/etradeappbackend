package com.etiya.etradeappbackend.api.requests;

import com.etiya.etradeappbackend.entities.PaymentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdatePaymentStatusRequest {

    @NotNull(message = "Odeme status bos olamaz")
    private PaymentStatus paymentStatus;
}
