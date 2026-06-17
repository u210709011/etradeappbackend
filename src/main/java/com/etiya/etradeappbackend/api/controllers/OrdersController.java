package com.etiya.etradeappbackend.api.controllers;

import com.etiya.etradeappbackend.api.requests.CreateOrderRequest;
import com.etiya.etradeappbackend.api.requests.CancelOrderRequest;
import com.etiya.etradeappbackend.api.requests.UpdateOrderStatusRequest;
import com.etiya.etradeappbackend.api.requests.UpdatePaymentStatusRequest;
import com.etiya.etradeappbackend.api.responses.BaseResponse;
import com.etiya.etradeappbackend.api.responses.OrderResponse;
import com.etiya.etradeappbackend.business.abstracts.IOrderService;
import com.etiya.etradeappbackend.entities.Order;
import com.etiya.etradeappbackend.exceptions.ResourceNotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

/**
 * OrdersController - Sipariş API endpoints
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
@Tag(name = "Order Management", description = "Sipariş yönetimi API'sı")
public class OrdersController {

    private final IOrderService orderService;

    @PostMapping
    @Operation(summary = "Yeni sipariş oluştur")
    public ResponseEntity<BaseResponse<OrderResponse>> createOrder(
            @Valid @RequestBody CreateOrderRequest request) {

        Order order = orderService.createOrder(
                request.getCustomerId(),
                request.getCartId(),
                request.getShippingAddress(),
                request.getShippingCity(),
                request.getShippingDistrict(),
                request.getShippingPostalCode(),
                request.getShippingCountry(),
                request.getRecipientName(),
                request.getRecipientPhone()
        );

        OrderResponse response = OrderResponse.fromEntity(order);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(BaseResponse.success(response, "Sipariş başarıyla oluşturuldu", 201));
    }

    @GetMapping("/{orderId}")
    @Operation(summary = "Sipariş bilgisini getir")
    public ResponseEntity<BaseResponse<OrderResponse>> getById(
            @PathVariable Long orderId) {

        Order order = orderService.getById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Siparis bulunamadi: " + orderId));

        OrderResponse response = OrderResponse.fromEntity(order);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Sipariş başarıyla getirildi", 200));
    }

    @GetMapping("/number/{orderNumber}")
    @Operation(summary = "Sipariş numarasıyla sipariş getir")
    public ResponseEntity<BaseResponse<OrderResponse>> getByOrderNumber(
            @PathVariable String orderNumber) {

        Order order = orderService.getByOrderNumber(orderNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Siparis bulunamadi: " + orderNumber));

        OrderResponse response = OrderResponse.fromEntity(order);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Sipariş başarıyla getirildi", 200));
    }

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Müşterinin siparişlerini getir")
    public ResponseEntity<BaseResponse<List<OrderResponse>>> getCustomerOrders(
            @PathVariable Long customerId) {

        var orders = orderService.getCustomerOrders(customerId, Pageable.unpaged());
        List<OrderResponse> responses = orders.stream()
                .map(OrderResponse::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(
                BaseResponse.success(responses, "Siparişler başarıyla getirildi", 200));
    }

    @PostMapping("/{orderId}/confirm")
    @Operation(summary = "Siparişi onayla")
    public ResponseEntity<BaseResponse<OrderResponse>> confirmOrder(
            @PathVariable Long orderId) {

        Order order = orderService.confirmOrder(orderId);
        OrderResponse response = OrderResponse.fromEntity(order);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Sipariş başarıyla onaylandı", 200));
    }

    @PostMapping("/{orderId}/cancel")
    @Operation(summary = "Siparişi iptal et")
    public ResponseEntity<BaseResponse<OrderResponse>> cancelOrder(
            @PathVariable Long orderId,
                        @Valid @RequestBody CancelOrderRequest request) {

                Order order = orderService.cancelOrder(request.getCustomerId(), orderId, request.getCancellationReason());
        OrderResponse response = OrderResponse.fromEntity(order);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Sipariş başarıyla iptal edildi", 200));
    }

    @PutMapping("/{orderId}/status")
    @Operation(summary = "Sipariş statüsünü güncelle")
    public ResponseEntity<BaseResponse<OrderResponse>> updateStatus(
            @PathVariable Long orderId,
                        @Valid @RequestBody UpdateOrderStatusRequest request) {

                Order order = orderService.updateOrderStatus(orderId, request.getStatus());
        OrderResponse response = OrderResponse.fromEntity(order);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Sipariş statüsü başarıyla güncellendi", 200));
    }

    @PutMapping("/{orderId}/payment-status")
    @Operation(summary = "Ödeme statüsünü güncelle")
    public ResponseEntity<BaseResponse<OrderResponse>> updatePaymentStatus(
            @PathVariable Long orderId,
                        @Valid @RequestBody UpdatePaymentStatusRequest request) {

                Order order = orderService.updatePaymentStatus(orderId, request.getPaymentStatus());
        OrderResponse response = OrderResponse.fromEntity(order);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Ödeme statüsü başarıyla güncellendi", 200));
    }

    @GetMapping
    @Operation(summary = "Tüm siparişleri getir")
    public ResponseEntity<BaseResponse<List<OrderResponse>>> getAllOrders() {

        var orders = orderService.getAllOrders(Pageable.unpaged());
        List<OrderResponse> responses = orders.getContent().stream()
                .map(OrderResponse::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(
                BaseResponse.success(responses, "Siparişler başarıyla getirildi", 200));
    }

    @GetMapping("/pending-shipments")
    @Operation(summary = "Gönderim bekleyen siparişleri getir")
    public ResponseEntity<BaseResponse<List<OrderResponse>>> getPendingShipments() {

        List<Order> orders = orderService.getPendingShipments();
        List<OrderResponse> responses = orders.stream()
                .map(OrderResponse::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(
                BaseResponse.success(responses, "Gönderim bekleyen siparişler başarıyla getirildi", 200));
    }
}
