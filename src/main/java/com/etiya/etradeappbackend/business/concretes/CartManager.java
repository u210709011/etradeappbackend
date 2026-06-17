package com.etiya.etradeappbackend.business.concretes;

import com.etiya.etradeappbackend.business.abstracts.ICartService;
import com.etiya.etradeappbackend.dataAccess.repositories.*;
import com.etiya.etradeappbackend.entities.*;
import com.etiya.etradeappbackend.exceptions.BusinessException;
import com.etiya.etradeappbackend.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.List;

/**
 * CartManager - Sepet Business Logic Implementation
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CartManager implements ICartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public Cart getOrCreateCart(Long customerId) {
        log.info("Müşteri için sepet alınıyor veya oluşturuluyor: {}", customerId);

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Müşteri bulunamadı: " + customerId));

        Optional<Cart> existingCart = cartRepository.findActiveCartByCustomerId(customerId);
        if (existingCart.isPresent()) {
            return existingCart.get();
        }

        Cart newCart = Cart.builder()
                .customer(customer)
                .status(CartStatus.ACTIVE)
                .build();

        Cart savedCart = cartRepository.save(newCart);
        log.info("Yeni sepet oluşturuldu: {} (Müşteri: {})", savedCart.getCartId(), customerId);

        return savedCart;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Cart> getActiveCart(Long customerId) {
        return cartRepository.findActiveCartByCustomerId(customerId);
    }

    @Override
    @Transactional
    public Cart addItemToCart(Long customerId, Long productId, Integer quantity) {
        log.info("Sepete ürün ekleniyor: {} - Müşteri: {}, Ürün: {}, Miktar: {}", 
                customerId, customerId, productId, quantity);

        Cart cart = getOrCreateCart(customerId);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: " + productId));

        if (!product.getIsActive()) {
            throw new BusinessException("Bu ürün artık satılmamaktadır");
        }

        if (quantity <= 0 || quantity > 999) {
            throw new BusinessException("Miktar 1-999 arasında olmalıdır");
        }

        if (product.getStockQuantity() < quantity) {
            throw new BusinessException("Yeterli stok bulunmamaktadır");
        }

        // Aynı ürün sepette var mı kontrol et
        Optional<CartItem> existingItem = cartItemRepository.findByCartAndProduct(cart.getCartId(), productId);

        CartItem cartItem;
        if (existingItem.isPresent()) {
            // Miktarı artır
            cartItem = existingItem.get();
            Integer newQuantity = cartItem.getQuantity() + quantity;
            if (newQuantity > 999) {
                throw new BusinessException("Sepetteki toplam miktar 999'u geçemez");
            }
            cartItem.setQuantity(newQuantity);
        } else {
            // Yeni ürün ekle
            cartItem = CartItem.builder()
                    .cart(cart)
                    .product(product)
                    .quantity(quantity)
                    .priceAtAddedTime(product.getDiscountPrice() != null ? product.getDiscountPrice() : product.getPrice())
                    .build();
        }

        cartItemRepository.save(cartItem);
        cart.setUpdatedDate(LocalDateTime.now());
        cartRepository.save(cart);

        log.info("Ürün sepete başarıyla eklendi: {} - Sepet: {}", productId, cart.getCartId());
        return cart;
    }

    @Override
    @Transactional
    public Cart updateCartItemQuantity(Long customerId, Long cartItemId, Integer quantity) {
        log.info("Sepet ürünü miktarı güncelleniyor: {} - Müşteri: {}, Miktar: {}", 
                cartItemId, customerId, quantity);

        Cart cart = getActiveCart(customerId)
                .orElseThrow(() -> new BusinessException("Müşterinin aktif sepeti yok"));

        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Sepet ürünü bulunamadı: " + cartItemId));

        if (!cartItem.getCart().getCartId().equals(cart.getCartId())) {
            throw new BusinessException("Bu ürün bu sepete ait değil");
        }

        if (quantity <= 0 || quantity > 999) {
            throw new BusinessException("Miktar 1-999 arasında olmalıdır");
        }

        cartItem.setQuantity(quantity);
        cartItemRepository.save(cartItem);

        cart.setUpdatedDate(LocalDateTime.now());
        cartRepository.save(cart);

        log.info("Sepet ürünü miktarı başarıyla güncellendi: {}", cartItemId);
        return cart;
    }

    @Override
    @Transactional
    public Cart removeItemFromCart(Long customerId, Long cartItemId) {
        log.info("Sepetten ürün kaldırılıyor: {} - Müşteri: {}", cartItemId, customerId);

        Cart cart = getActiveCart(customerId)
                .orElseThrow(() -> new BusinessException("Müşterinin aktif sepeti yok"));

        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Sepet ürünü bulunamadı: " + cartItemId));

        if (!cartItem.getCart().getCartId().equals(cart.getCartId())) {
            throw new BusinessException("Bu ürün bu sepete ait değil");
        }

        cartItemRepository.delete(cartItem);
        cart.setUpdatedDate(LocalDateTime.now());
        cartRepository.save(cart);

        log.info("Sepet ürünü başarıyla kaldırıldı: {}", cartItemId);
        return cart;
    }

    @Override
    @Transactional
    public void clearCart(Long customerId) {
        log.info("Sepet temizleniyor: {}", customerId);

        Cart cart = getActiveCart(customerId)
                .orElseThrow(() -> new BusinessException("Müşterinin aktif sepeti yok"));

        cartItemRepository.deleteByCart_CartId(cart.getCartId());
        cart.setUpdatedDate(LocalDateTime.now());
        cartRepository.save(cart);

        log.info("Sepet başarıyla temizlendi: {}", customerId);
    }

    @Override
    @Transactional(readOnly = true)
    public CartSummary calculateCartTotal(Long cartId) {
        log.info("Sepet toplamı hesaplanıyor: {}", cartId);

        cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Sepet bulunamadı: " + cartId));

        List<CartItem> items = cartItemRepository.findByCart_CartId(cartId);

        double subtotal = items.stream()
                .mapToDouble(item -> item.getPriceAtAddedTime() * item.getQuantity())
                .sum();

        double tax = subtotal * 0.18; // KDV %18
        double discount = 0.0; // Gelecek için ayrılmış
        double total = subtotal + tax - discount;
        int itemCount = items.size();

        return new CartSummary() {
            @Override
            public Double getSubtotal() { return subtotal; }

            @Override
            public Double getTax() { return tax; }

            @Override
            public Double getDiscount() { return discount; }

            @Override
            public Double getTotal() { return total; }

            @Override
            public Integer getItemCount() { return itemCount; }
        };
    }

    @Override
    @Transactional(readOnly = true)
    public Integer getCartItemCount(Long customerId) {
        Cart cart = getActiveCart(customerId)
                .orElseThrow(() -> new BusinessException("Müşterinin aktif sepeti yok"));

        Integer count = cartItemRepository.countTotalItemsInCart(cart.getCartId());
        return count != null ? count : 0;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cart> getAbandonedCarts() {
        LocalDateTime thirtyDaysAgo = LocalDateTime.now().minusDays(30);
        return cartRepository.findOldAbandonedCarts(thirtyDaysAgo);
    }

    @Override
    @Transactional
    public void convertCartToOrder(Long cartId) {
        log.info("Sepet sipariş haline dönüştürülüyor: {}", cartId);

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Sepet bulunamadı: " + cartId));

        cart.setStatus(CartStatus.CONVERTED);
        cartRepository.save(cart);

        log.info("Sepet başarıyla sipariş haline dönüştürüldü: {}", cartId);
    }
}
