package com.etiya.etradeappbackend.api.requests;

import com.etiya.etradeappbackend.entities.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateOrderStatusRequest {

    @NotNull(message = "Siparis status bos olamaz")
    private OrderStatus status;
}
