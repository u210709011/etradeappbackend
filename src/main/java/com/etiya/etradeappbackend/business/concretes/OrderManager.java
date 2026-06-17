package com.etiya.etradeappbackend.business.concretes;

import com.etiya.etradeappbackend.business.abstracts.IOrderService;
import com.etiya.etradeappbackend.business.abstracts.IProductService;
import com.etiya.etradeappbackend.business.abstracts.ICartService;
import com.etiya.etradeappbackend.dataAccess.repositories.*;
import com.etiya.etradeappbackend.entities.*;
import com.etiya.etradeappbackend.exceptions.BusinessException;
import com.etiya.etradeappbackend.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * OrderManager - Sipariş Business Logic Implementation
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class OrderManager implements IOrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartRepository cartRepository;
    private final CustomerRepository customerRepository;
    private final IProductService productService;
    private final ICartService cartService;

    private static final AtomicLong orderCounter = new AtomicLong(1);

    @Override
    @Transactional
    public Order createOrder(Long customerId, Long cartId, String shippingAddress, String shippingCity,
                            String shippingDistrict, Integer shippingPostalCode, String shippingCountry,
                            String recipientName, String recipientPhone) {
        log.info("Sipariş oluşturuluyor: Müşteri: {}, Sepet: {}", customerId, cartId);

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Müşteri bulunamadı: " + customerId));

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Sepet bulunamadı: " + cartId));

        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new BusinessException("Sepet boş, sipariş oluşturulamaz");
        }

        // Sipariş numarası oluştur: ORD-YYYYMMDD-XXXX
        String orderNumber = generateOrderNumber();

        // Sepet toplamını hesapla
        ICartService.CartSummary cartSummary = cartService.calculateCartTotal(cartId);

        // Siparişi oluştur
        Order order = Order.builder()
                .orderNumber(orderNumber)
                .customer(customer)
                .status(OrderStatus.PENDING)
                .paymentStatus(PaymentStatus.PENDING)
                .subtotal(cartSummary.getSubtotal())
                .taxAmount(cartSummary.getTax())
                .discountAmount(cartSummary.getDiscount())
                .totalAmount(cartSummary.getTotal())
                .shippingAddress(shippingAddress)
                .shippingCity(shippingCity)
                .shippingDistrict(shippingDistrict)
                .shippingPostalCode(shippingPostalCode)
                .shippingCountry(shippingCountry)
                .recipientName(recipientName)
                .recipientPhone(recipientPhone)
                .orderDate(LocalDateTime.now())
                .expectedDeliveryDate(calculateExpectedDeliveryDate(null))
                .build();

        Order savedOrder = orderRepository.save(order);

        // Sepet ürünlerini sipariş ürünlerine dönüştür
        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = OrderItem.builder()
                    .order(savedOrder)
                    .product(cartItem.getProduct())
                    .productName(cartItem.getProduct().getProductName())
                    .productCode(cartItem.getProduct().getProductCode())
                    .quantity(cartItem.getQuantity())
                    .unitPrice(cartItem.getPriceAtAddedTime())
                    .totalPrice(cartItem.getPriceAtAddedTime() * cartItem.getQuantity())
                    .build();

            orderItemRepository.save(orderItem);
        }

        // Sepeti sipariş haline dönüştür
        cartService.convertCartToOrder(cartId);

        log.info("Sipariş başarıyla oluşturuldu: {} (ID: {})", orderNumber, savedOrder.getOrderId());
        return savedOrder;
    }

    @Override
    @Transactional
    public Order confirmOrder(Long orderId) {
        log.info("Sipariş onaylanıyor: {}", orderId);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Sipariş bulunamadı: " + orderId));

        if (!order.getStatus().equals(OrderStatus.PENDING)) {
            throw new BusinessException("Sadece PENDING statüsündeki siparişler onaylanabilir");
        }

        if (!order.getPaymentStatus().equals(PaymentStatus.PAID)) {
            throw new BusinessException("Ödeme yapılmadan sipariş onaylanamaz");
        }

        order.setStatus(OrderStatus.CONFIRMED);

        // Stok azalt
        List<OrderItem> orderItems = orderItemRepository.findByOrder_OrderId(orderId);
        for (OrderItem item : orderItems) {
            productService.decreaseStock(item.getProduct().getProductId(), item.getQuantity());
        }

        Order confirmedOrder = orderRepository.save(order);
        log.info("Sipariş başarıyla onaylandı: {}", orderId);

        return confirmedOrder;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Order> getById(Long orderId) {
        return orderRepository.findById(orderId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Order> getByOrderNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Order> getCustomerOrders(Long customerId, Pageable pageable) {
        return orderRepository.findByCustomer_CustomerId(customerId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getCustomerOrdersRecent(Long customerId) {
        return orderRepository.findByCustomer_CustomerIdOrderByOrderDateDesc(customerId);
    }

    @Override
    @Transactional
    public Order updateOrderStatus(Long orderId, OrderStatus status) {
        log.info("Sipariş statüsü güncelleniyor: {} -> {}", orderId, status);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Sipariş bulunamadı: " + orderId));

        order.setStatus(status);
        Order updatedOrder = orderRepository.save(order);

        log.info("Sipariş statüsü başarıyla güncellendi: {}", orderId);
        return updatedOrder;
    }

    @Override
    @Transactional
    public Order updatePaymentStatus(Long orderId, PaymentStatus paymentStatus) {
        log.info("Ödeme statüsü güncelleniyor: {} -> {}", orderId, paymentStatus);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Sipariş bulunamadı: " + orderId));

        order.setPaymentStatus(paymentStatus);

        // Ödeme yapıldıysa status'u PENDING'den CONFIRMED'e çevir
        if (paymentStatus.equals(PaymentStatus.PAID) && order.getStatus().equals(OrderStatus.PENDING)) {
            order.setStatus(OrderStatus.CONFIRMED);
        }

        Order updatedOrder = orderRepository.save(order);
        log.info("Ödeme statüsü başarıyla güncellendi: {}", orderId);

        return updatedOrder;
    }

    @Override
    @Transactional
    public Order cancelOrder(Long customerId, Long orderId, String reason) {
        log.info("Sipariş iptal ediliyor: {} - Müşteri: {}", orderId, customerId);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Sipariş bulunamadı: " + orderId));

        if (!order.getCustomer().getCustomerId().equals(customerId)) {
            throw new BusinessException("Bu sipariş size ait değil");
        }

        if (!order.getStatus().equals(OrderStatus.PENDING) && !order.getStatus().equals(OrderStatus.CONFIRMED)) {
            throw new BusinessException("Sadece PENDING veya CONFIRMED siparişler iptal edilebilir");
        }

        order.setStatus(OrderStatus.CANCELLED);
        order.setCancellationReason(reason);

        // Stok geri ekle
        List<OrderItem> orderItems = orderItemRepository.findByOrder_OrderId(orderId);
        for (OrderItem item : orderItems) {
            productService.increaseStock(item.getProduct().getProductId(), item.getQuantity());
        }

        Order cancelledOrder = orderRepository.save(order);
        log.info("Sipariş başarıyla iptal edildi: {}", orderId);

        return cancelledOrder;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getCancellableOrders(Long customerId) {
        return orderRepository.findCancellableOrdersByCustomer(customerId);
    }

    @Override
    @Transactional
    public Order updateShippingInfo(Long orderId, String shippingAddress, String recipientPhone) {
        log.info("Gönderim bilgileri güncelleniyor: {}", orderId);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Sipariş bulunamadı: " + orderId));

        if (!order.getStatus().equals(OrderStatus.PENDING) && !order.getStatus().equals(OrderStatus.CONFIRMED)) {
            throw new BusinessException("Gönderim bilgileri sadece PENDING veya CONFIRMED siparişlerde değiştirilebilir");
        }

        order.setShippingAddress(shippingAddress);
        order.setRecipientPhone(recipientPhone);

        Order updatedOrder = orderRepository.save(order);
        log.info("Gönderim bilgileri başarıyla güncellendi: {}", orderId);

        return updatedOrder;
    }

    @Override
    @Transactional(readOnly = true)
    public LocalDateTime calculateExpectedDeliveryDate(Long orderId) {
        return LocalDateTime.now().plusDays(7);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Order> getAllOrders(Pageable pageable) {
        return orderRepository.findAllByOrderByOrderDateDesc(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getOrdersByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return orderRepository.findOrdersByDateRange(startDate, endDate);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getPendingShipments() {
        return orderRepository.findPendingShipments();
    }

    /**
     * Sipariş numarası oluştur: ORD-YYYYMMDD-XXXX
     */
    private String generateOrderNumber() {
        LocalDateTime now = LocalDateTime.now();
        String dateStr = now.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        long counter = orderCounter.getAndIncrement();
        return String.format("ORD-%s-%04d", dateStr, counter % 10000);
    }
}
