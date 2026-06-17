package com.etiya.etradeappbackend.entities;

import lombok.*;
import lombok.experimental.SuperBuilder;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Cart Entity - Sepet Modeli
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Entity
@Table(name = "carts", indexes = {
        @Index(name = "idx_customer_id", columnList = "customer_id", unique = true)
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true, exclude = {"customer", "items"})
@ToString(exclude = {"customer", "items"})
public class Cart extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_id")
    private Long cartId;

    /**
     * 1-to-1: Bir müşterinin bir aktif sepeti olabilir
     */
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false, referencedColumnName = "customer_id", unique = true)
    private Customer customer;

    @Column(name = "status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private CartStatus status = CartStatus.ACTIVE;

    @Column(name = "abandoned_date")
    private LocalDateTime abandonedDate;

    /**
     * 1-to-Many: Bir sepetin birden fazla ürün detayı olabilir
     */
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items;
}
