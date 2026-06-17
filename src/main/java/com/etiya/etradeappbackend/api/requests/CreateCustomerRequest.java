package com.etiya.etradeappbackend.api.requests;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * CreateCustomerRequest - Müşteri oluşturma isteği
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateCustomerRequest {

    @NotBlank(message = "Ad boş olamaz")
    @Size(min = 2, max = 50, message = "Ad 2-50 karakter olmalıdır")
    @JsonProperty("firstName")
    private String firstName;

    @NotBlank(message = "Soyad boş olamaz")
    @Size(min = 2, max = 50, message = "Soyad 2-50 karakter olmalıdır")
    @JsonProperty("lastName")
    private String lastName;

    @NotBlank(message = "Email boş olamaz")
    @Email(message = "Geçerli bir email adı giriniz")
    @JsonProperty("email")
    private String email;

    @NotBlank(message = "Şifre boş olamaz")
    @Size(min = 6, max = 100, message = "Şifre 6-100 karakter olmalıdır")
    @JsonProperty("password")
    private String password;

    @NotBlank(message = "Telefon boş olamaz")
    @Size(min = 10, max = 15, message = "Telefon 10-15 karakter olmalıdır")
    @JsonProperty("phoneNumber")
    private String phoneNumber;

    @NotBlank(message = "Adres boş olamaz")
    @JsonProperty("address")
    private String address;

    @NotBlank(message = "Şehir boş olamaz")
    @JsonProperty("city")
    private String city;

    @NotBlank(message = "İlçe boş olamaz")
    @JsonProperty("district")
    private String district;

    @JsonProperty("postalCode")
    private String postalCode;

    @JsonProperty("country")
    @Builder.Default
    private String country = "Turkey";
}
