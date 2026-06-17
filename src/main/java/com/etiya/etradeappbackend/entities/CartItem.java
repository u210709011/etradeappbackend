package com.etiya.etradeappbackend.entities;

import lombok.*;
import lombok.experimental.SuperBuilder;
import jakarta.persistence.*;

/**
 * CartItem Entity - Sepet Ürünü Modeli
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Entity
@Table(name = "cart_items", indexes = {
        @Index(name = "idx_cart_id", columnList = "cart_id"),
        @Index(name = "idx_product_id", columnList = "product_id")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true, exclude = {"cart", "product"})
@ToString(exclude = {"cart", "product"})
public class CartItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_item_id")
    private Long cartItemId;

    /**
     * Many-to-One: Birden fazla sepet ürünü bir sepete ait olur
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cart_id", nullable = false, referencedColumnName = "cart_id")
    private Cart cart;

    /**
     * Many-to-One: Birden fazla sepet ürünü aynı ürüne referans verebilir
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false, referencedColumnName = "product_id")
    private Product product;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    /**
     * Ürün sepete eklendiğinde fiyat snapshot'ı
     * Fiyat değişse bile bu değer değişmez (tarihsel veri)
     */
    @Column(name = "price_at_added_time", nullable = false)
    private Double priceAtAddedTime;
}
