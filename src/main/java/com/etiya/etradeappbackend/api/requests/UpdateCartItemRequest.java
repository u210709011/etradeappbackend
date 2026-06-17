package com.etiya.etradeappbackend.api.requests;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateCartItemRequest {

    @NotNull(message = "Miktar bos olamaz")
    @Min(value = 1, message = "Miktar en az 1 olmalidir")
    private Integer quantity;
}
