package com.etiya.etradeappbackend.api.controllers;

import com.etiya.etradeappbackend.api.requests.CreateCustomerRequest;
import com.etiya.etradeappbackend.api.requests.LoginCustomerRequest;
import com.etiya.etradeappbackend.api.requests.ChangePasswordRequest;
import com.etiya.etradeappbackend.api.requests.UpdateCustomerRequest;
import com.etiya.etradeappbackend.api.responses.BaseResponse;
import com.etiya.etradeappbackend.api.responses.CustomerResponse;
import com.etiya.etradeappbackend.business.abstracts.ICustomerService;
import com.etiya.etradeappbackend.entities.Customer;
import com.etiya.etradeappbackend.exceptions.ResourceNotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

/**
 * CustomersController - Müşteri API endpoints
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
@Tag(name = "Customer Management", description = "Müşteri yönetimi API'sı")
public class CustomersController {

    private final ICustomerService customerService;

    @PostMapping("/register")
    @Operation(summary = "Yeni müşteri kaydı")
    public ResponseEntity<BaseResponse<CustomerResponse>> register(
            @Valid @RequestBody CreateCustomerRequest request) {

        Customer customer = Customer.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(request.getPassword())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .city(request.getCity())
                .district(request.getDistrict())
                .postalCode(request.getPostalCode() == null || request.getPostalCode().isBlank() ? null : Integer.valueOf(request.getPostalCode()))
                .country(request.getCountry())
                .build();

        Customer savedCustomer = customerService.register(customer);
        CustomerResponse response = CustomerResponse.fromEntity(savedCustomer);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(BaseResponse.success(response, "Müşteri başarıyla kaydedildi", 201));
    }

    @PostMapping("/login")
    @Operation(summary = "Müşteri girişi")
    public ResponseEntity<BaseResponse<CustomerResponse>> login(
                        @Valid @RequestBody LoginCustomerRequest request) {

                Customer customer = customerService.login(request.getEmail(), request.getPassword());
        CustomerResponse response = CustomerResponse.fromEntity(customer);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Başarıyla giriş yapıldı", 200));
    }

    @GetMapping("/{customerId}")
    @Operation(summary = "Müşteri bilgisini getir")
    public ResponseEntity<BaseResponse<CustomerResponse>> getById(
            @PathVariable Long customerId) {

        Customer customer = customerService.getById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Musteri bulunamadi: " + customerId));

        CustomerResponse response = CustomerResponse.fromEntity(customer);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Müşteri başarıyla getirildi", 200));
    }

    @PutMapping("/{customerId}")
    @Operation(summary = "Müşteri profilini güncelle")
    public ResponseEntity<BaseResponse<CustomerResponse>> updateProfile(
            @PathVariable Long customerId,
            @Valid @RequestBody UpdateCustomerRequest request) {

        Customer customer = Customer.builder()
                .customerId(customerId)
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .city(request.getCity())
                .district(request.getDistrict())
                .postalCode(request.getPostalCode() == null || request.getPostalCode().isBlank() ? null : Integer.valueOf(request.getPostalCode()))
                .country(request.getCountry())
                .build();

        Customer updatedCustomer = customerService.updateProfile(customerId, customer);
        CustomerResponse response = CustomerResponse.fromEntity(updatedCustomer);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Profil başarıyla güncellendi", 200));
    }

    @PostMapping("/{customerId}/change-password")
    @Operation(summary = "Müşteri şifresi değiştir")
    public ResponseEntity<BaseResponse<String>> changePassword(
            @PathVariable Long customerId,
                        @Valid @RequestBody ChangePasswordRequest request) {

                customerService.changePassword(customerId, request.getOldPassword(), request.getNewPassword());

        return ResponseEntity.ok(
                BaseResponse.success("Şifre başarıyla değiştirildi", 200));
    }

    @DeleteMapping("/{customerId}")
    @Operation(summary = "Müşteri hesabını deaktif et")
    public ResponseEntity<BaseResponse<String>> deactivateAccount(
            @PathVariable Long customerId) {

        customerService.deactivateAccount(customerId);

        return ResponseEntity.ok(
                BaseResponse.success("Hesap başarıyla deaktif edildi", 200));
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Email ile müşteri ara")
    public ResponseEntity<BaseResponse<CustomerResponse>> getByEmail(
            @PathVariable String email) {

        Customer customer = customerService.getByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Musteri bulunamadi: " + email));

        CustomerResponse response = CustomerResponse.fromEntity(customer);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Müşteri başarıyla getirildi", 200));
    }
}
