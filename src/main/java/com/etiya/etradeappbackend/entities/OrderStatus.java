package com.etiya.etradeappbackend.entities;

/**
 * Sipariş Durumu Enum'ı
 *
 * @author Senior Java Developer
 * @version 1.0
 */
public enum OrderStatus {
    PENDING("Ödeme Bekleniyor"),
    CONFIRMED("Onaylandı"),
    SHIPPED("Gönderimi Yapıldı"),
    DELIVERED("Teslim Edildi"),
    CANCELLED("İptal Edildi");

    private final String displayName;

    OrderStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
