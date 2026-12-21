package com.uteq.sgcf.exception;

/** Cliente inexistente (HTTP 404). */
public class ClienteNoEncontradoException extends RuntimeException {
    public ClienteNoEncontradoException(Long id) {
        super("Cliente no encontrado con id " + id);
    }
}
