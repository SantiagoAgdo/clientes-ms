package com.santiago.testdevsu.service;

import com.santiago.testdevsu.entity.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteService {
    Cliente crearCliente(Cliente cliente);
    Optional<Cliente> obtenerCliente(Long id);
    List<Cliente> obtenerTodos();
    Cliente actualizarCliente(Long id, Cliente clienteDetalles);
    void eliminarCliente(Long id);
}
