package com.etiya.etradeappbackend.business.abstracts;

import com.etiya.etradeappbackend.entities.Cart;
import java.util.Optional;
import java.util.List;

/**
 * ICartService - Sepet Business Logic Interface
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
public interface ICartService {

    /**
     * Müşteri için sepet oluştur veya al
     * 
     * @param customerId müşteri ID'si
     * @return müşteriye ait sepet
     */
    Cart getOrCreateCart(Long customerId);

    /**
     * Müşterinin aktif sepetini getir
     * 
     * @param customerId müşteri ID'si
     * @return aktif sepet varsa Optional içinde döner
     */
    Optional<Cart> getActiveCart(Long customerId);

    /**
     * Sepete ürün ekle
     * 
     * @param customerId müşteri ID'si
     * @param productId ürün ID'si
     * @param quantity eklenecek miktar
     * @return güncellenmiş sepet
     */
    Cart addItemToCart(Long customerId, Long productId, Integer quantity);

    /**
     * Sepetteki ürün miktarını güncelle
     * 
     * @param customerId müşteri ID'si
     * @param cartItemId sepet ürünü ID'si
     * @param quantity yeni miktar
     * @return güncellenmiş sepet
     */
    Cart updateCartItemQuantity(Long customerId, Long cartItemId, Integer quantity);

    /**
     * Sepetten ürünü çıkar
     * 
     * @param customerId müşteri ID'si
     * @param cartItemId sepet ürünü ID'si
     * @return güncellenmiş sepet
     */
    Cart removeItemFromCart(Long customerId, Long cartItemId);

    /**
     * Sepeti temizle (tüm ürünleri kaldır)
     * 
     * @param customerId müşteri ID'si
     */
    void clearCart(Long customerId);

    /**
     * Sepet toplamını hesapla
     * 
     * @param cartId sepet ID'si
     * @return sepet özeti (subtotal, tax, discount, total)
     */
    CartSummary calculateCartTotal(Long cartId);

    /**
     * Sepetteki ürün sayısını getir
     * 
     * @param customerId müşteri ID'si
     * @return ürün sayısı
     */
    Integer getCartItemCount(Long customerId);

    /**
     * Terk edilen sepetleri getir
     * 
     * @return terk edilen sepetlerin listesi
     */
    List<Cart> getAbandonedCarts();

    /**
     * Sepeti siparişe dönüştür
     * 
     * @param cartId sepet ID'si
     */
    void convertCartToOrder(Long cartId);

    /**
     * Interface for Cart Summary
     */
    interface CartSummary {
        Double getSubtotal();
        Double getTax();
        Double getDiscount();
        Double getTotal();
        Integer getItemCount();
    }
}
