package com.uteq.sgcf.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Modelo de dominio: cliente del sistema comercial y de facturación.
 * Es un objeto de datos simple (no es un bean de Spring) e independiente de HTTP y de bases de datos.
 */
public class Cliente {

    private Long id;                    // identificador único autogenerado
    private String identificacion;      // cédula (10 dígitos) o RUC (13 dígitos); única
    private String tipoCliente;         // NATURAL o EMPRESA
    private String nombre;              // nombre completo o razón social
    private String correo;              // correo electrónico; único
    private String telefono;
    private String direccion;
    private String ciudad;
    private BigDecimal limiteCredito;
    private LocalDate fechaRegistro;    // se asigna automáticamente
    private boolean activo = true;

    public Cliente() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String identificacion) { this.identificacion = identificacion; }

    public String getTipoCliente() { return tipoCliente; }
    public void setTipoCliente(String tipoCliente) { this.tipoCliente = tipoCliente; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public BigDecimal getLimiteCredito() { return limiteCredito; }
    public void setLimiteCredito(BigDecimal limiteCredito) { this.limiteCredito = limiteCredito; }

    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
