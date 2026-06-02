package com.tallermaik.equipo_futbol.exception;

public class InsufficientDataException extends RuntimeException {

    public static final String DEFAULT_MESSAGE = "no hay suficiente información";

    public InsufficientDataException() {
        super(DEFAULT_MESSAGE);
    }

    public InsufficientDataException(String message) {
        super(message);
    }
}
