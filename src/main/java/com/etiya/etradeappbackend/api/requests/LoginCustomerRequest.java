package com.etiya.etradeappbackend.api.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginCustomerRequest {

    @NotBlank(message = "Email bos olamaz")
    @Email(message = "Gecerli bir email girin")
    private String email;

    @NotBlank(message = "Sifre bos olamaz")
    private String password;
}
