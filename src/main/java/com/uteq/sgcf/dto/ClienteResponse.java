package com.uteq.sgcf.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/** DTO de salida: contrato JSON que recibe el cliente HTTP (separado del modelo). */
public record ClienteResponse(
    Long id,
    String codigo,
    String identificacion,
    String tipoCliente,
    String nombre,
    String correo,
    String telefono,
    String direccion,
    String ciudad,
    BigDecimal limiteCredito,
    LocalDate fechaRegistro,
    boolean activo
) {}
