package com.uteq.sgcf.service;

import com.uteq.sgcf.dto.ClienteRequest;
import com.uteq.sgcf.dto.ClienteResponse;

import java.util.List;

/** Contrato de la lógica de negocio de clientes. */
public interface ClienteService {

    List<ClienteResponse> listar();

    ClienteResponse buscarPorId(Long id);

    ClienteResponse registrar(ClienteRequest request);

    ClienteResponse actualizar(Long id, ClienteRequest request);

    void eliminar(Long id);
}
