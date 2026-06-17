package com.etiya.etradeappbackend.entities;

import lombok.*;
import lombok.experimental.SuperBuilder;
import jakarta.persistence.*;

/**
 * OrderItem Entity - Sipariş Ürünü Modeli
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Entity
@Table(name = "order_items", indexes = {
        @Index(name = "idx_order_id", columnList = "order_id"),
        @Index(name = "idx_product_id", columnList = "product_id")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true, exclude = {"order", "product"})
@ToString(exclude = {"order", "product"})
public class OrderItem extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_item_id")
    private Long orderItemId;

    /**
     * Many-to-One: Birden fazla sipariş ürünü bir siparişe ait olur
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false, referencedColumnName = "order_id")
    private Order order;

    /**
     * Many-to-One: Birden fazla sipariş ürünü aynı ürüne referans verebilir
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false, referencedColumnName = "product_id")
    private Product product;

    /**
     * Ürün bilgileri snapshot'ı (Tarihsel veri)
     * Ürün verileri değişse bile bu alanlar değişmez
     */
    @Column(name = "product_name", nullable = false, length = 150)
    private String productName;

    @Column(name = "product_code", nullable = false, length = 50)
    private String productCode;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "unit_price", nullable = false)
    private Double unitPrice;

    @Column(name = "total_price", nullable = false)
    private Double totalPrice;

    @Column(name = "notes", length = 500)
    private String notes;
}
