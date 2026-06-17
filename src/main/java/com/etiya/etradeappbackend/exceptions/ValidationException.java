package com.etiya.etradeappbackend.exceptions;

/**
 * ValidationException - Validasyon hatası durumunda fırlatılan exception
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
public class ValidationException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor
     *
     * @param message hata mesajı
     */
    public ValidationException(String message) {
        super(message);
    }

    /**
     * Constructor
     *
     * @param message hata mesajı
     * @param cause hata sebebi
     */
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
