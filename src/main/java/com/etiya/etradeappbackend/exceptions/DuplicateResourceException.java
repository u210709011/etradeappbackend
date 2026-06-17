package com.etiya.etradeappbackend.exceptions;

/**
 * DuplicateResourceException - Duplicate kaynak durumunda fırlatılan exception
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
public class DuplicateResourceException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor
     *
     * @param message hata mesajı
     */
    public DuplicateResourceException(String message) {
        super(message);
    }

    /**
     * Constructor
     *
     * @param message hata mesajı
     * @param cause hata sebebi
     */
    public DuplicateResourceException(String message, Throwable cause) {
        super(message, cause);
    }
}
