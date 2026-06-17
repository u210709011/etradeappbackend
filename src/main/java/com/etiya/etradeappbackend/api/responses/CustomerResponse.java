package com.etiya.etradeappbackend.api.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.etiya.etradeappbackend.entities.Customer;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * CustomerResponse - Müşteri yanıt
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerResponse {

    @JsonProperty("customerId")
    private Long customerId;

    @JsonProperty("firstName")
    private String firstName;

    @JsonProperty("lastName")
    private String lastName;

    @JsonProperty("email")
    private String email;

    @JsonProperty("phoneNumber")
    private String phoneNumber;

    @JsonProperty("address")
    private String address;

    @JsonProperty("city")
    private String city;

    @JsonProperty("district")
    private String district;

    @JsonProperty("postalCode")
    private Integer postalCode;

    @JsonProperty("country")
    private String country;

    @JsonProperty("status")
    private String status;

    @JsonProperty("totalSpent")
    private Double totalSpent;

    @JsonProperty("isActive")
    private Boolean isActive;

    @JsonProperty("createdDate")
    private LocalDateTime createdDate;

    @JsonProperty("lastLoginDate")
    private LocalDateTime lastLoginDate;

    public static CustomerResponse fromEntity(Customer customer) {
        return CustomerResponse.builder()
                .customerId(customer.getCustomerId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .phoneNumber(customer.getPhoneNumber())
                .address(customer.getAddress())
                .city(customer.getCity())
                .district(customer.getDistrict())
                .postalCode(customer.getPostalCode())
                .country(customer.getCountry())
                .status(customer.getStatus())
                .totalSpent(customer.getTotalSpent())
                .isActive(customer.getIsActive())
                .createdDate(customer.getCreatedDate())
                .lastLoginDate(customer.getLastLoginDate())
                .build();
    }
}
