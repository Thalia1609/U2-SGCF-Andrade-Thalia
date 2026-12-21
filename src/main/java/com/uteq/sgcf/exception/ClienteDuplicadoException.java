package com.uteq.sgcf.exception;

/** Identificación o correo ya registrados (HTTP 409). */
public class ClienteDuplicadoException extends RuntimeException {
    public ClienteDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
