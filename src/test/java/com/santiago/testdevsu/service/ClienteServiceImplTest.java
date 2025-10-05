package com.santiago.testdevsu.service;


import com.santiago.testdevsu.entity.Cliente;
import com.santiago.testdevsu.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceImplTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteServiceImpl clienteService;

    @Test
    void cuandoCreaCliente_entoncesRetornaClienteGuardado() {
        // Arrange
        Cliente cliente = new Cliente();
        cliente.setNombre("Jose Lema");
        cliente.setContrasena("1234");

        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);

        // Act
        Cliente clienteGuardado = clienteService.crearCliente(cliente);

        // Assert
        assertNotNull(clienteGuardado);
        assertEquals("Jose Lema", clienteGuardado.getNombre());
        verify(clienteRepository, times(1)).save(cliente);
    }
}