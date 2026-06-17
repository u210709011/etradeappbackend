package com.etiya.etradeappbackend.exceptions;

/**
 * ResourceNotFoundException - Kaynak bulunamadığında fırlatılan exception
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor
     *
     * @param message hata mesajı
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructor
     *
     * @param message hata mesajı
     * @param cause hata sebebi
     */
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
