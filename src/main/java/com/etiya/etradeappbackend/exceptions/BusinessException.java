package com.etiya.etradeappbackend.exceptions;

/**
 * BusinessException - İş kuralı ihlali durumunda fırlatılan exception
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
public class BusinessException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor
     *
     * @param message hata mesajı
     */
    public BusinessException(String message) {
        super(message);
    }

    /**
     * Constructor
     *
     * @param message hata mesajı
     * @param cause hata sebebi
     */
    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
