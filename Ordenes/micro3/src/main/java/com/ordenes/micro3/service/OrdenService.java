package com.ordenes.micro3.service;

import com.ordenes.micro3.model.Orden;
import com.ordenes.micro3.repository.OrdenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrdenService {

    @Autowired
    private OrdenRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    public List<Orden> listarTodas(){
        return repository.findAll();

    }

    public Orden guardarOrden(Orden orden) {
        
        // 1. Llamar a Clientes (Puerto 8083)
        String urlCliente = "http://localhost:8083/api/clientes/" + orden.getClienteId();
        try {
            restTemplate.getForObject(urlCliente, Object.class);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "¡Error! El cliente con ID " + orden.getClienteId() + " no existe.");
        }

        // 2. Llamar a Productos (Puerto 8082)
        String urlProducto = "http://localhost:8082/api/productos/" + orden.getProductoId();
        try {
            restTemplate.getForObject(urlProducto, Object.class);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "¡Error! El producto con ID " + orden.getProductoId() + " no existe.");
        }

        // 3. Si ambos existen, procedemos a guardar la orden
        if (orden.getEstado() == null || orden.getEstado().isEmpty()) {
            orden.setEstado("en proceso");
        }
        
        // ¡Esta era la línea que probablemente se borró!
        return repository.save(orden); 
    }
    public void eliminarOrden(Long id) {
        repository.deleteById(id);
    }

    public Orden actualizarOrden(Long id, Orden ordenActualizada) {
        // 1. Buscamos si la orden existe
        Orden ordenExistente = repository.findById(id).orElse(null);
        
        if (ordenExistente != null) {
            // 2. Actualizamos solo los datos que pueden cambiar
            ordenExistente.setCantidad(ordenActualizada.getCantidad());
            ordenExistente.setEstado(ordenActualizada.getEstado());
            
            // 3. Guardamos los cambios en la base de datos
            return repository.save(ordenExistente);
        }
        return null; 
    }
}