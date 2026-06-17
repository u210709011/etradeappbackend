package com.etiya.etradeappbackend.business.abstracts;

import com.etiya.etradeappbackend.entities.Order;
import com.etiya.etradeappbackend.entities.OrderStatus;
import com.etiya.etradeappbackend.entities.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.List;

/**
 * IOrderService - Sipariş Business Logic Interface
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
public interface IOrderService {

    /**
     * Sepetten sipariş oluştur (Checkout)
     * 
     * @param customerId müşteri ID'si
     * @param cartId sepet ID'si
     * @param shippingAddress kargo adresi
     * @param shippingCity kargo şehir
     * @param shippingDistrict kargo ilçe
     * @param shippingPostalCode kargo posta kodu
     * @param shippingCountry kargo ülke
     * @param recipientName alıcı adı
     * @param recipientPhone alıcı telefonu
     * @return oluşturulan sipariş
     */
    Order createOrder(Long customerId, Long cartId, String shippingAddress, String shippingCity,
                      String shippingDistrict, Integer shippingPostalCode, String shippingCountry,
                      String recipientName, String recipientPhone);

    /**
     * Siparişi onayla (Ödeme sonrası)
     * 
     * @param orderId sipariş ID'si
     * @return onaylanmış sipariş
     */
    Order confirmOrder(Long orderId);

    /**
     * Sipariş ID'sine göre getir
     * 
     * @param orderId sipariş ID'si
     * @return sipariş nesnesi varsa Optional içinde döner
     */
    Optional<Order> getById(Long orderId);

    /**
     * Sipariş numarasına göre getir
     * 
     * @param orderNumber sipariş numarası
     * @return sipariş nesnesi varsa Optional içinde döner
     */
    Optional<Order> getByOrderNumber(String orderNumber);

    /**
     * Müşterinin siparişlerini getir (Pagination ile)
     * 
     * @param customerId müşteri ID'si
     * @param pageable sayfalama parametreleri
     * @return sayfalanmış sipariş listesi
     */
    Page<Order> getCustomerOrders(Long customerId, Pageable pageable);

    /**
     * Müşterinin son siparişlerini getir
     * 
     * @param customerId müşteri ID'si
     * @return siparişlerin listesi (tarihe göre descending)
     */
    List<Order> getCustomerOrdersRecent(Long customerId);

    /**
     * Siparişin statüsünü güncelle
     * 
     * @param orderId sipariş ID'si
     * @param status yeni status
     * @return güncellenmiş sipariş
     */
    Order updateOrderStatus(Long orderId, OrderStatus status);

    /**
     * Ödeme statüsünü güncelle
     * 
     * @param orderId sipariş ID'si
     * @param paymentStatus yeni ödeme status'u
     * @return güncellenmiş sipariş
     */
    Order updatePaymentStatus(Long orderId, PaymentStatus paymentStatus);

    /**
     * Siparişi iptal et (Müşteri)
     * 
     * @param customerId müşteri ID'si
     * @param orderId sipariş ID'si
     * @param reason iptal nedeni
     * @return iptal edilmiş sipariş
     */
    Order cancelOrder(Long customerId, Long orderId, String reason);

    /**
     * İptal edilebilir siparişleri getir
     * 
     * @param customerId müşteri ID'si
     * @return iptal edilebilir siparişlerin listesi
     */
    List<Order> getCancellableOrders(Long customerId);

    /**
     * Gönderim bilgisini güncelle
     * 
     * @param orderId sipariş ID'si
     * @param shippingAddress yeni adres
     * @param recipientPhone yeni telefon
     * @return güncellenmiş sipariş
     */
    Order updateShippingInfo(Long orderId, String shippingAddress, String recipientPhone);

    /**
     * Tahmini teslim tarihini hesapla
     * 
     * @param orderId sipariş ID'si
     * @return tahmini teslim tarihi
     */
    LocalDateTime calculateExpectedDeliveryDate(Long orderId);

    /**
     * Tüm siparişleri getir (Admin - Pagination ile)
     * 
     * @param pageable sayfalama parametreleri
     * @return sayfalanmış sipariş listesi
     */
    Page<Order> getAllOrders(Pageable pageable);

    /**
     * Status'a göre siparişleri getir (Admin)
     * 
     * @param status sipariş durumu
     * @return siparişlerin listesi
     */
    List<Order> getOrdersByStatus(OrderStatus status);

    /**
     * Tarih aralığında siparişleri getir (Admin)
     * 
     * @param startDate başlangıç tarihi
     * @param endDate bitiş tarihi
     * @return siparişlerin listesi
     */
    List<Order> getOrdersByDateRange(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Teslim edilmemiş siparişleri getir
     * 
     * @return teslim edilmemiş siparişlerin listesi
     */
    List<Order> getPendingShipments();
}
