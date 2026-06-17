package com.etiya.etradeappbackend.api.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChangePasswordRequest {

    @NotBlank(message = "Eski sifre bos olamaz")
    private String oldPassword;

    @NotBlank(message = "Yeni sifre bos olamaz")
    @Size(min = 8, max = 100, message = "Yeni sifre 8-100 karakter arasinda olmali")
    private String newPassword;
}
