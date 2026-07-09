package com.inventario.controller;

import com.inventario.model.Inventario;
import com.inventario.repository.InventarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.List;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    @Autowired
    private InventarioRepository inventarioRepository;

    private final RestClient restClient = RestClient.builder()
            .baseUrl("http://localhost:8081/api/productos")
            .build();

    @GetMapping
    public List<Inventario> obtenerTodos() {
        return inventarioRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody Inventario inventario) {
        try {
            
            ResponseEntity<Object> respuesta = restClient.get()
                    .uri("/" + inventario.getProductoId())
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, (request, response) -> {
                        throw new RestClientException("Error HTTP en el microservicio");
                    })
                    .toEntity(Object.class);

            
            if (respuesta.getBody() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("{\"error\": \"El producto con ID " + inventario.getProductoId() + " devolvió datos vacíos o no existe.\"}");
            }

            
            Inventario guardado = inventarioRepository.save(inventario);
            return ResponseEntity.ok(guardado);

        } catch (RestClientException e) {
            
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("{\"error\": \"El producto con ID " + inventario.getProductoId() + " no existe en el sistema o servicio caído.\"}");
        }
    }

    @GetMapping("/producto/{productoId}")
    public ResponseEntity<Inventario> obtenerPorProducto(@PathVariable Long productoId) {
        return inventarioRepository.findByProductoId(productoId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        return inventarioRepository.findById(id)
                .map(inventario -> {
                    inventarioRepository.delete(inventario);
                    return ResponseEntity.ok("{\"mensaje\": \"Inventario con ID " + id + " eliminado con éxito.\"}");
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("{\"error\": \"El inventario con ID " + id + " no existe.\"}"));
    }
}