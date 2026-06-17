package com.etiya.etradeappbackend.dataAccess.repositories;

import com.etiya.etradeappbackend.entities.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

/**
 * CartItem Repository - Sepet Ürünü veri erişim arayüzü
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    /**
     * Sepet ID'sine göre sepet ürünlerini sorgula
     *
     * @param cartId sepet ID'si
     * @return Sepet ürünlerinin listesi
     */
    List<CartItem> findByCart_CartId(Long cartId);

    /**
     * Sepet ve ürün ID'sine göre sepet ürünü sorgula
     *
     * @param cartId sepet ID'si
     * @param productId ürün ID'si
     * @return CartItem nesnesi varsa Optional içinde döner
     */
    @Query("SELECT ci FROM CartItem ci WHERE ci.cart.cartId = :cartId AND ci.product.productId = :productId")
    Optional<CartItem> findByCartAndProduct(@Param("cartId") Long cartId, @Param("productId") Long productId);

    /**
     * Sepet ID'sine göre toplam ürün sayısını hesapla
     *
     * @param cartId sepet ID'si
     * @return toplam ürün sayısı
     */
    @Query("SELECT SUM(ci.quantity) FROM CartItem ci WHERE ci.cart.cartId = :cartId")
    Integer countTotalItemsInCart(@Param("cartId") Long cartId);

    /**
     * Sepet ID'sine göre sepet ürünleri sil
     *
     * @param cartId sepet ID'si
     */
    void deleteByCart_CartId(Long cartId);

    /**
     * Sepet ID'sine göre sepet ürünü var mı kontrol et
     *
     * @param cartId sepet ID'si
     * @return var ise true, yoksa false
     */
    boolean existsByCart_CartId(Long cartId);
}
