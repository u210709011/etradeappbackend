package com.etiya.etradeappbackend.entities;

/**
 * Ödeme Durumu Enum'ı
 *
 * @author Senior Java Developer
 * @version 1.0
 */
public enum PaymentStatus {
    PENDING("Ödeme Bekleniyor"),
    PAID("Ödeme Yapıldı"),
    FAILED("Ödeme Başarısız"),
    REFUNDED("Para İade Edildi");

    private final String displayName;

    PaymentStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
