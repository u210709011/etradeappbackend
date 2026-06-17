package com.etiya.etradeappbackend.api.requests;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * CreateOrderRequest - Sipariş oluşturma isteği
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateOrderRequest {

    @NotNull(message = "Musteri ID bos olamaz")
    @JsonProperty("customerId")
    private Long customerId;

    @NotNull(message = "Sepet ID boş olamaz")
    @JsonProperty("cartId")
    private Long cartId;

    @NotBlank(message = "Gönderim adresi boş olamaz")
    @JsonProperty("shippingAddress")
    private String shippingAddress;

    @NotBlank(message = "Şehir boş olamaz")
    @JsonProperty("shippingCity")
    private String shippingCity;

    @NotBlank(message = "İlçe boş olamaz")
    @JsonProperty("shippingDistrict")
    private String shippingDistrict;

    @NotNull(message = "Posta kodu boş olamaz")
    @JsonProperty("shippingPostalCode")
    private Integer shippingPostalCode;

    @NotBlank(message = "Ülke boş olamaz")
    @JsonProperty("shippingCountry")
    private String shippingCountry;

    @NotBlank(message = "Alıcı adı boş olamaz")
    @JsonProperty("recipientName")
    private String recipientName;

    @NotBlank(message = "Alıcı telefonu boş olamaz")
    @JsonProperty("recipientPhone")
    private String recipientPhone;
}
