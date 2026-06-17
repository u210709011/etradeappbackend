package com.etiya.etradeappbackend.dataAccess.repositories;

import com.etiya.etradeappbackend.entities.Cart;
import com.etiya.etradeappbackend.entities.CartStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.List;

/**
 * Cart Repository - Sepet veri erişim arayüzü
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    /**
     * Müşteri ID'sine göre aktif sepeti sorgula
     *
     * @param customerId müşteri ID'si
     * @return Cart nesnesi varsa Optional içinde döner
     */
    Optional<Cart> findByCustomer_CustomerIdAndStatus(Long customerId, CartStatus status);

    /**
     * Müşteri ID'sine göre sepeti sorgula (Aktif sepeti)
     *
     * @param customerId müşteri ID'si
     * @return Aktif Cart nesnesi varsa Optional içinde döner
     */
    @Query("SELECT c FROM Cart c WHERE c.customer.customerId = :customerId AND c.status = 'ACTIVE'")
    Optional<Cart> findActiveCartByCustomerId(@Param("customerId") Long customerId);

    /**
     * Terk edilen sepetleri sorgula
     *
     * @return Terk edilen sepetlerin listesi
     */
    List<Cart> findByStatus(CartStatus status);

    /**
     * Belirli tarihten eski terk edilen sepetleri sorgula
     *
     * @param abandonedDate terk edilen tarih
     * @return Eski terk edilen sepetlerin listesi
     */
    @Query("SELECT c FROM Cart c WHERE c.status = 'ABANDONED' AND c.abandonedDate <= :abandonedDate")
    List<Cart> findOldAbandonedCarts(@Param("abandonedDate") LocalDateTime abandonedDate);

    /**
     * Müşteri tarafından sepet var mı kontrol et
     *
     * @param customerId müşteri ID'si
     * @return var ise true, yoksa false
     */
    boolean existsByCustomer_CustomerId(Long customerId);

    /**
     * Belirli satüdeki sepetleri sorgula
     *
     * @param status sepet durumu
     * @return Sepet listesi
     */
    List<Cart> findByStatusOrderByCreatedDateDesc(CartStatus status);
}
