package com.uteq.sgcf;

import com.uteq.sgcf.dto.ClienteRequest;
import com.uteq.sgcf.dto.ClienteResponse;
import com.uteq.sgcf.exception.ClienteDuplicadoException;
import com.uteq.sgcf.exception.ClienteNoEncontradoException;
import com.uteq.sgcf.exception.ReglaNegocioException;
import com.uteq.sgcf.service.ClienteService;
import com.uteq.sgcf.service.ClienteServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/** Pruebas unitarias de la lógica de negocio (sin levantar Spring). */
class ClienteServiceImplTest {

    private ClienteService service;

    @BeforeEach
    void preparar() {
        service = new ClienteServiceImpl();
    }

    private ClienteRequest natural(String id, String correo, String limite) {
        return new ClienteRequest(id, "NATURAL", "Cliente de Prueba", correo, "0990000000",
            "Calle 1", "Quevedo", new BigDecimal(limite), null);
    }

    @Test
    void registraYGeneraIdAutomatico() {
        ClienteResponse a = service.registrar(natural("1700000001", "a@example.com", "1000.00"));
        ClienteResponse b = service.registrar(natural("1700000002", "b@example.com", "1000.00"));
        assertEquals(1L, a.id());
        assertEquals(2L, b.id());
        assertEquals("CLI-0001", a.codigo());
        assertTrue(a.activo());
        assertEquals(2, service.listar().size());
    }

    @Test
    void identificacionDuplicadaLanzaConflicto() {
        service.registrar(natural("1700000001", "a@example.com", "1000.00"));
        assertThrows(ClienteDuplicadoException.class,
            () -> service.registrar(natural("1700000001", "otro@example.com", "1000.00")));
    }

    @Test
    void correoDuplicadoLanzaConflicto() {
        service.registrar(natural("1700000001", "a@example.com", "1000.00"));
        assertThrows(ClienteDuplicadoException.class,
            () -> service.registrar(natural("1700000002", "A@example.com", "1000.00")));
    }

    @Test
    void empresaConCedulaViolaReglaDeNegocio() {
        ClienteRequest req = new ClienteRequest("1700000001", "EMPRESA", "Empresa de Prueba",
            "e@example.com", "0990000000", "Calle 1", "Quito", new BigDecimal("1000.00"), null);
        assertThrows(ReglaNegocioException.class, () -> service.registrar(req));
    }

    @Test
    void creditoDePersonaNaturalNoPuedeSuperarElMaximo() {
        assertThrows(ReglaNegocioException.class,
            () -> service.registrar(natural("1700000001", "a@example.com", "5000.01")));
    }

    @Test
    void actualizaYEliminaCliente() {
        ClienteResponse creado = service.registrar(natural("1700000001", "a@example.com", "1000.00"));
        ClienteResponse actualizado = service.actualizar(creado.id(),
            natural("1700000001", "nuevo@example.com", "2000.00"));
        assertEquals("nuevo@example.com", actualizado.correo());
        service.eliminar(creado.id());
        assertThrows(ClienteNoEncontradoException.class, () -> service.buscarPorId(creado.id()));
    }
}
