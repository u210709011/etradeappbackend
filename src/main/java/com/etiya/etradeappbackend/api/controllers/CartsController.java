package com.etiya.etradeappbackend.api.controllers;

import com.etiya.etradeappbackend.api.requests.AddToCartRequest;
import com.etiya.etradeappbackend.api.requests.UpdateCartItemRequest;
import com.etiya.etradeappbackend.api.responses.BaseResponse;
import com.etiya.etradeappbackend.api.responses.CartSummaryResponse;
import com.etiya.etradeappbackend.business.abstracts.ICartService;
import com.etiya.etradeappbackend.entities.Cart;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

/**
 * CartsController - Sepet API endpoints
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@RestController
@RequestMapping("/api/v1/carts")
@RequiredArgsConstructor
@Tag(name = "Cart Management", description = "Sepet yönetimi API'sı")
public class CartsController {

    private final ICartService cartService;

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Müşterinin sepetini getir veya oluştur")
    public ResponseEntity<BaseResponse<String>> getOrCreateCart(
            @PathVariable Long customerId) {

        Cart cart = cartService.getOrCreateCart(customerId);

        return ResponseEntity.ok(
                BaseResponse.success("Sepet ID: " + cart.getCartId(), 200));
    }

        @PostMapping("/customer/{customerId}/items")
    @Operation(summary = "Sepete ürün ekle")
    public ResponseEntity<BaseResponse<String>> addItemToCart(
                        @PathVariable Long customerId,
            @Valid @RequestBody AddToCartRequest request) {
                cartService.addItemToCart(customerId, request.getProductId(), request.getQuantity());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(BaseResponse.success("Ürün sepete başarıyla eklendi", 201));
    }

        @PutMapping("/customer/{customerId}/items/{cartItemId}")
        @Operation(summary = "Sepet urunu miktarini guncelle")
        public ResponseEntity<BaseResponse<String>> updateCartItem(
                        @PathVariable Long customerId,
                        @PathVariable Long cartItemId,
                        @Valid @RequestBody UpdateCartItemRequest request) {

                cartService.updateCartItemQuantity(customerId, cartItemId, request.getQuantity());
                return ResponseEntity.ok(BaseResponse.success("Sepet urunu miktari guncellendi", 200));
        }

    @GetMapping("/{cartId}/summary")
    @Operation(summary = "Sepet özetini getir")
    public ResponseEntity<BaseResponse<CartSummaryResponse>> getCartSummary(
            @PathVariable Long cartId) {

        ICartService.CartSummary summary = cartService.calculateCartTotal(cartId);

        CartSummaryResponse response = CartSummaryResponse.builder()
                .subtotal(summary.getSubtotal())
                .tax(summary.getTax())
                .discount(summary.getDiscount())
                .total(summary.getTotal())
                .itemCount(summary.getItemCount())
                .build();

        return ResponseEntity.ok(
                BaseResponse.success(response, "Sepet özeti başarıyla getirildi", 200));
    }

        @DeleteMapping("/customer/{customerId}/items/{cartItemId}")
    @Operation(summary = "Sepetten ürün kaldır")
    public ResponseEntity<BaseResponse<String>> removeItemFromCart(
                        @PathVariable Long customerId,
            @PathVariable Long cartItemId) {

                cartService.removeItemFromCart(customerId, cartItemId);

        return ResponseEntity.ok(
                BaseResponse.success("Ürün sepetten başarıyla kaldırıldı", 200));
    }

        @DeleteMapping("/customer/{customerId}/clear")
    @Operation(summary = "Sepeti temizle")
    public ResponseEntity<BaseResponse<String>> clearCart(
                        @PathVariable Long customerId) {

                cartService.clearCart(customerId);

        return ResponseEntity.ok(
                BaseResponse.success("Sepet başarıyla temizlendi", 200));
    }
}
