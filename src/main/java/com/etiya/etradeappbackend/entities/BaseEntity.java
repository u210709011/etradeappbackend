package com.etiya.etradeappbackend.entities;

import lombok.*;
import lombok.experimental.SuperBuilder;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Base Entity - Tüm Entity'lerin türeceği parent class
 * Ortak alanları içerir: createdDate, updatedDate, deletedDate, isActive
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@MappedSuperclass
@SuperBuilder
public abstract class BaseEntity {

    /**
     * Kaydın oluşturulma tarihi
     */
    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    /**
     * Kaydın en son güncellenme tarihi
     */
    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    /**
     * Kaydın silinme tarihi (Soft Delete için)
     */
    @Column(name = "deleted_date")
    private LocalDateTime deletedDate;

    /**
     * Kaydın aktif/pasif durumu
     */
    @Column(name = "is_active", nullable = false)
    @Builder.Default
    private Boolean isActive = true;

    /**
     * JPA @PrePersist hook - Yeni kayıt oluşturulduğunda çağrılır
     */
    @PrePersist
    protected void onCreate() {
        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();
        if (this.isActive == null) {
            this.isActive = true;
        }
    }

    /**
     * JPA @PreUpdate hook - Kayıt güncellendiğinde çağrılır
     */
    @PreUpdate
    protected void onUpdate() {
        this.updatedDate = LocalDateTime.now();
    }
}
