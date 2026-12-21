package com.uteq.sgcf.exception;

import java.time.LocalDateTime;
import java.util.Map;

/** Estructura uniforme de las respuestas de error en JSON. */
public record ApiError(
    LocalDateTime timestamp,
    int status,
    String error,
    String mensaje,
    Map<String, String> detalles
) {}
