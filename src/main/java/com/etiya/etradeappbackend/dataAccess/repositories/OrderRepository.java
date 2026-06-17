package com.etiya.etradeappbackend.dataAccess.repositories;

import com.etiya.etradeappbackend.entities.Order;
import com.etiya.etradeappbackend.entities.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.List;

/**
 * Order Repository - Sipariş veri erişim arayüzü
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    /**
     * Sipariş numarasına göre sorgula
     *
     * @param orderNumber sipariş numarası
     * @return Order nesnesi varsa Optional içinde döner
     */
    Optional<Order> findByOrderNumber(String orderNumber);

    /**
     * Müşteri ID'sine göre siparişleri sorgula (Pagination ile)
     *
     * @param customerId müşteri ID'si
     * @param pageable sayfalama parametreleri
     * @return Sayfalanmış sipariş listesi
     */
    Page<Order> findByCustomer_CustomerId(Long customerId, Pageable pageable);

    /**
     * Müşteri ID'sine göre siparişleri sorgula
     *
     * @param customerId müşteri ID'si
     * @return Siparişlerin listesi
     */
    List<Order> findByCustomer_CustomerIdOrderByOrderDateDesc(Long customerId);

    /**
     * Status'una göre siparişleri sorgula
     *
     * @param status sipariş durumu
     * @return Aynı statüdeki siparişlerin listesi
     */
    List<Order> findByStatus(OrderStatus status);

    /**
     * Belirli status'ta ve müşteriye ait siparişleri sorgula
     *
     * @param customerId müşteri ID'si
     * @param status sipariş durumu
     * @return Siparişlerin listesi
     */
    List<Order> findByCustomer_CustomerIdAndStatus(Long customerId, OrderStatus status);

    /**
     * İptal edilebilir siparişleri sorgula
     *
     * @param customerId müşteri ID'si
     * @return İptal edilebilir (PENDING, CONFIRMED) siparişlerin listesi
     */
    @Query("SELECT o FROM Order o WHERE o.customer.customerId = :customerId AND (o.status = 'PENDING' OR o.status = 'CONFIRMED')")
    List<Order> findCancellableOrdersByCustomer(@Param("customerId") Long customerId);

    /**
     * Belirli tarih aralığında oluşturulan siparişleri sorgula
     *
     * @param startDate başlangıç tarihi
     * @param endDate bitiş tarihi
     * @return Tarih aralığındaki siparişlerin listesi
     */
    @Query("SELECT o FROM Order o WHERE o.orderDate BETWEEN :startDate AND :endDate")
    List<Order> findOrdersByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    /**
     * Teslim edilmemiş siparişleri sorgula
     *
     * @return Teslim edilmemiş siparişlerin listesi
     */
    @Query("SELECT o FROM Order o WHERE o.status != 'DELIVERED' AND o.status != 'CANCELLED'")
    List<Order> findPendingShipments();

    /**
     * Sipariş numarası ile sipariş var mı kontrol et
     *
     * @param orderNumber sipariş numarası
     * @return var ise true, yoksa false
     */
    boolean existsByOrderNumber(String orderNumber);

    /**
     * Admin için tüm siparişleri sorgula (Pagination ile)
     *
     * @param pageable sayfalama parametreleri
     * @return Sayfalanmış sipariş listesi
     */
    Page<Order> findAllByOrderByOrderDateDesc(Pageable pageable);
}
