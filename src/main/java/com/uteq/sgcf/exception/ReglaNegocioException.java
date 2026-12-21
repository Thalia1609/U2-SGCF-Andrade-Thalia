package com.uteq.sgcf.exception;

/** Incumplimiento de una regla de negocio (HTTP 400). */
public class ReglaNegocioException extends RuntimeException {
    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}
