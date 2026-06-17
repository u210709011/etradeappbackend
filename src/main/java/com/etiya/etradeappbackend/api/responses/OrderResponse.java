package com.etiya.etradeappbackend.api.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.etiya.etradeappbackend.entities.Order;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * OrderResponse - Sipariş yanıt
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {

    @JsonProperty("orderId")
    private Long orderId;

    @JsonProperty("orderNumber")
    private String orderNumber;

    @JsonProperty("customerId")
    private Long customerId;

    @JsonProperty("customerName")
    private String customerName;

    @JsonProperty("status")
    private String status;

    @JsonProperty("paymentStatus")
    private String paymentStatus;

    @JsonProperty("subtotal")
    private Double subtotal;

    @JsonProperty("taxAmount")
    private Double taxAmount;

    @JsonProperty("discountAmount")
    private Double discountAmount;

    @JsonProperty("totalAmount")
    private Double totalAmount;

    @JsonProperty("shippingAddress")
    private String shippingAddress;

    @JsonProperty("shippingCity")
    private String shippingCity;

    @JsonProperty("shippingDistrict")
    private String shippingDistrict;

    @JsonProperty("shippingPostalCode")
    private Integer shippingPostalCode;

    @JsonProperty("shippingCountry")
    private String shippingCountry;

    @JsonProperty("recipientName")
    private String recipientName;

    @JsonProperty("recipientPhone")
    private String recipientPhone;

    @JsonProperty("orderDate")
    private LocalDateTime orderDate;

    @JsonProperty("expectedDeliveryDate")
    private LocalDateTime expectedDeliveryDate;

    @JsonProperty("isActive")
    private Boolean isActive;

    public static OrderResponse fromEntity(Order order) {
        return OrderResponse.builder()
                .orderId(order.getOrderId())
                .orderNumber(order.getOrderNumber())
                .customerId(order.getCustomer().getCustomerId())
                .customerName(order.getCustomer().getFirstName() + " " + order.getCustomer().getLastName())
                .status(order.getStatus().name())
                .paymentStatus(order.getPaymentStatus().name())
                .subtotal(order.getSubtotal())
                .taxAmount(order.getTaxAmount())
                .discountAmount(order.getDiscountAmount())
                .totalAmount(order.getTotalAmount())
                .shippingAddress(order.getShippingAddress())
                .shippingCity(order.getShippingCity())
                .shippingDistrict(order.getShippingDistrict())
                .shippingPostalCode(order.getShippingPostalCode())
                .shippingCountry(order.getShippingCountry())
                .recipientName(order.getRecipientName())
                .recipientPhone(order.getRecipientPhone())
                .orderDate(order.getOrderDate())
                .expectedDeliveryDate(order.getExpectedDeliveryDate())
                .isActive(order.getIsActive())
                .build();
    }
}
