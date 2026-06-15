package com.clientes.service;

import com.clientes.model.Cliente;
import com.clientes.repository.ClienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class ClienteServiceTest {

    @Mock
    private ClienteRepository repository;

    @InjectMocks
    private ClienteService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void listarTodos_debeRetornarListaDeClientes() {
        Cliente cliente = new Cliente();
        cliente.setNombre("Ana");
        when(repository.findAll()).thenReturn(List.of(cliente));

        List<Cliente> resultado = service.listarTodos();

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getNombre()).isEqualTo("Ana");
    }

    @Test
    void guardarCliente_debeGuardarElCliente() {
        Cliente cliente = new Cliente();
        cliente.setNombre("Carlos");
        when(repository.save(cliente)).thenReturn(cliente);

        Cliente resultado = service.guardarCliente(cliente);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getNombre()).isEqualTo("Carlos");
    }

    @Test
    void buscarPorId_cuandoExiste_debeRetornarCliente() {
        Cliente cliente = new Cliente();
        cliente.setId(1L);
        cliente.setNombre("Jorge");
        when(repository.findById(1L)).thenReturn(Optional.of(cliente));

        Cliente resultado = service.buscarPorId(1L);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(1L);
        assertThat(resultado.getNombre()).isEqualTo("Jorge");
    }

    @Test
    void actualizarCliente_cuandoExiste_debeActualizarYGuardar() {
        Cliente existente = new Cliente();
        existente.setId(1L);
        existente.setNombre("Clara");
        existente.setApellidos("Pérez");
        existente.setRut("12345678-9");
        existente.setEmail("clara@mail.com");
        existente.setTelefono("123456789");

        Cliente actualizado = new Cliente();
        actualizado.setNombre("Clara Actualizada");
        actualizado.setApellidos("Pérez Gómez");
        actualizado.setRut("12345678-9");
        actualizado.setEmail("clara.actualizada@mail.com");
        actualizado.setTelefono("987654321");

        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(repository.save(any(Cliente.class))).thenReturn(existente);

        Cliente resultado = service.actualizarCliente(1L, actualizado);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getNombre()).isEqualTo("Clara Actualizada");
        assertThat(resultado.getEmail()).isEqualTo("clara.actualizada@mail.com");
    }
}
