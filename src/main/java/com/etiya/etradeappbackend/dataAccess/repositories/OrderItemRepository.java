package com.etiya.etradeappbackend.dataAccess.repositories;

import com.etiya.etradeappbackend.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * OrderItem Repository - Sipariş Ürünü veri erişim arayüzü
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    /**
     * Sipariş ID'sine göre sipariş ürünlerini sorgula
     *
     * @param orderId sipariş ID'si
     * @return Sipariş ürünlerinin listesi
     */
    List<OrderItem> findByOrder_OrderId(Long orderId);

    /**
     * Ürün ID'sine göre sipariş ürünlerini sorgula
     *
     * @param productId ürün ID'si
     * @return Sipariş ürünlerinin listesi
     */
    List<OrderItem> findByProduct_ProductId(Long productId);

    /**
     * Sipariş ID'sine göre toplam satış tutarını hesapla
     *
     * @param orderId sipariş ID'si
     * @return toplam satış tutarı
     */
    @Query("SELECT SUM(oi.totalPrice) FROM OrderItem oi WHERE oi.order.orderId = :orderId")
    Double calculateTotalByOrder(@Param("orderId") Long orderId);

    /**
     * Sipariş ID'sine göre toplam ürün sayısını hesapla
     *
     * @param orderId sipariş ID'si
     * @return toplam ürün sayısı
     */
    @Query("SELECT SUM(oi.quantity) FROM OrderItem oi WHERE oi.order.orderId = :orderId")
    Integer countTotalItemsInOrder(@Param("orderId") Long orderId);

    /**
     * Sipariş ID'sine göre sipariş ürünleri sil
     *
     * @param orderId sipariş ID'si
     */
    void deleteByOrder_OrderId(Long orderId);

    /**
     * Sipariş ID'sine göre sipariş ürünü var mı kontrol et
     *
     * @param orderId sipariş ID'si
     * @return var ise true, yoksa false
     */
    boolean existsByOrder_OrderId(Long orderId);
}
