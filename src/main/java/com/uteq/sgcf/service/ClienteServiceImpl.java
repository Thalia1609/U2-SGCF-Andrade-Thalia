package com.uteq.sgcf.service;

import com.uteq.sgcf.dto.ClienteRequest;
import com.uteq.sgcf.dto.ClienteResponse;
import com.uteq.sgcf.exception.ClienteDuplicadoException;
import com.uteq.sgcf.exception.ClienteNoEncontradoException;
import com.uteq.sgcf.exception.ReglaNegocioException;
import com.uteq.sgcf.model.Cliente;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementación con almacenamiento temporal en memoria (LinkedHashMap).
 * Al ser un @Service (singleton), el controlador REST y el controlador Web comparten la misma colección.
 */
@Service
public class ClienteServiceImpl implements ClienteService {

    private static final BigDecimal LIMITE_MAXIMO_NATURAL = new BigDecimal("5000.00");

    // Colección en memoria: clave = id, valor = cliente (mantiene el orden de inserción)
    private final Map<Long, Cliente> clientes = new LinkedHashMap<>();
    private long siguienteId = 1;   // generación automática de identificadores

    @Override
    public synchronized List<ClienteResponse> listar() {
        List<ClienteResponse> lista = new ArrayList<>();
        for (Cliente c : clientes.values()) {
            lista.add(aResponse(c));
        }
        return lista;
    }

    @Override
    public synchronized ClienteResponse buscarPorId(Long id) {
        return aResponse(obtener(id));
    }

    @Override
    public synchronized ClienteResponse registrar(ClienteRequest req) {
        validarReglas(req);                                       // RN2 y RN3
        validarDuplicados(req, null);                             // RN1
        Cliente c = new Cliente();
        c.setId(siguienteId++);
        c.setFechaRegistro(LocalDate.now());
        copiar(c, req);
        c.setActivo(req.activo() == null || req.activo());
        clientes.put(c.getId(), c);
        return aResponse(c);
    }

    @Override
    public synchronized ClienteResponse actualizar(Long id, ClienteRequest req) {
        Cliente c = obtener(id);
        validarReglas(req);
        validarDuplicados(req, id);
        copiar(c, req);
        if (req.activo() != null) c.setActivo(req.activo());
        return aResponse(c);
    }

    @Override
    public synchronized void eliminar(Long id) {
        obtener(id);
        clientes.remove(id);
    }

    // ---------- reglas de negocio ----------

    /** RN1: la identificación y el correo no pueden repetirse (409). */
    private void validarDuplicados(ClienteRequest req, Long idActual) {
        String identificacion = req.identificacion().trim();
        String correo = req.correo().trim();
        for (Cliente existente : clientes.values()) {
            if (existente.getId().equals(idActual)) continue;
            if (existente.getIdentificacion().equals(identificacion)) {
                throw new ClienteDuplicadoException(
                    "Ya existe un cliente con la identificación " + identificacion);
            }
            if (existente.getCorreo().equalsIgnoreCase(correo)) {
                throw new ClienteDuplicadoException("Ya existe un cliente con el correo " + correo);
            }
        }
    }

    /** RN2 y RN3 (400). */
    private void validarReglas(ClienteRequest req) {
        String tipo = req.tipoCliente().trim().toUpperCase();
        int longitud = req.identificacion().trim().length();

        // RN2: NATURAL usa cédula (10 dígitos); EMPRESA usa RUC (13 dígitos)
        if (tipo.equals("NATURAL") && longitud != 10) {
            throw new ReglaNegocioException("Un cliente NATURAL debe registrarse con cédula de 10 dígitos");
        }
        if (tipo.equals("EMPRESA") && longitud != 13) {
            throw new ReglaNegocioException("Un cliente EMPRESA debe registrarse con RUC de 13 dígitos");
        }
        // RN3: el crédito de una persona natural no puede superar 5000.00
        if (tipo.equals("NATURAL") && req.limiteCredito().compareTo(LIMITE_MAXIMO_NATURAL) > 0) {
            throw new ReglaNegocioException(
                "El límite de crédito de un cliente NATURAL no puede superar " + LIMITE_MAXIMO_NATURAL);
        }
    }

    // ---------- utilitarios ----------

    private Cliente obtener(Long id) {
        Cliente c = clientes.get(id);
        if (c == null) throw new ClienteNoEncontradoException(id);
        return c;
    }

    private void copiar(Cliente c, ClienteRequest r) {
        c.setIdentificacion(r.identificacion().trim());
        c.setTipoCliente(r.tipoCliente().trim().toUpperCase());
        c.setNombre(r.nombre().trim());
        c.setCorreo(r.correo().trim());
        c.setTelefono(r.telefono().trim());
        c.setDireccion(r.direccion().trim());
        c.setCiudad(r.ciudad().trim());
        c.setLimiteCredito(r.limiteCredito());
    }

    private ClienteResponse aResponse(Cliente c) {
        return new ClienteResponse(c.getId(), String.format("CLI-%04d", c.getId()),
            c.getIdentificacion(), c.getTipoCliente(), c.getNombre(), c.getCorreo(),
            c.getTelefono(), c.getDireccion(), c.getCiudad(), c.getLimiteCredito(),
            c.getFechaRegistro(), c.isActivo());
    }
}
