package com.etiya.etradeappbackend.entities;

/**
 * Sepet Durumu Enum'ı
 *
 * @author Senior Java Developer
 * @version 1.0
 */
public enum CartStatus {
    ACTIVE("Aktif"),
    ABANDONED("Terk Edildi"),
    CONVERTED("Sipariş Haline Dönüştürüldü");

    private final String displayName;

    CartStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
