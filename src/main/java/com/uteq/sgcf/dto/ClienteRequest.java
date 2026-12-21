package com.uteq.sgcf.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/** DTO de entrada para registrar (POST) y actualizar (PUT) un cliente. */
public record ClienteRequest(
    @NotBlank(message = "La identificación es obligatoria")
    @Pattern(regexp = "\\d{10}|\\d{13}",
             message = "La identificación debe tener 10 dígitos (cédula) o 13 dígitos (RUC)")
    String identificacion,

    @NotBlank(message = "El tipo de cliente es obligatorio")
    @Pattern(regexp = "(?i)NATURAL|EMPRESA", message = "El tipo de cliente debe ser NATURAL o EMPRESA")
    String tipoCliente,

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 120, message = "El nombre debe tener entre 3 y 120 caracteres")
    String nombre,

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo no tiene un formato válido")
    String correo,

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "\\d{7,10}", message = "El teléfono debe tener entre 7 y 10 dígitos")
    String telefono,

    @NotBlank(message = "La dirección es obligatoria")
    @Size(max = 150, message = "La dirección no puede superar 150 caracteres")
    String direccion,

    @NotBlank(message = "La ciudad es obligatoria")
    @Size(max = 60, message = "La ciudad no puede superar 60 caracteres")
    String ciudad,

    @NotNull(message = "El límite de crédito es obligatorio")
    @DecimalMin(value = "0.00", message = "El límite de crédito no puede ser negativo")
    @Digits(integer = 8, fraction = 2, message = "El límite admite hasta 8 enteros y 2 decimales")
    BigDecimal limiteCredito,

    Boolean activo
) {}
