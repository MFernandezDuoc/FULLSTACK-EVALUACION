package com.clientes.service;

import com.clientes.model.Cliente;
import com.clientes.repository.ClienteRepository;

import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    public Cliente guardarCliente(Cliente cliente) {
        return repository.save(cliente);
    }

    public void eliminarCliente(Long id) {
        repository.deleteById(id);
    }
    public Cliente buscarPorId(Long id) {
        // Busca por ID, y si no lo encuentra devuelve null
        return repository.findById(id).orElse(null); 
    }

    public Cliente actualizarCliente(Long id, Cliente clienteActualizado) {
        Cliente clienteExistente = repository.findById(id).orElse(null);
        
        if (clienteExistente != null) {
            // Actualizamos los datos del cliente
            clienteExistente.setNombre(clienteActualizado.getNombre());
            clienteExistente.setApellidos(clienteActualizado.getApellidos());
            clienteExistente.setRut(clienteActualizado.getRut());
            clienteExistente.setEmail(clienteActualizado.getEmail());
            clienteExistente.setTelefono(clienteActualizado.getTelefono());
            
            return repository.save(clienteExistente);
        }
        return null;
    }

}
