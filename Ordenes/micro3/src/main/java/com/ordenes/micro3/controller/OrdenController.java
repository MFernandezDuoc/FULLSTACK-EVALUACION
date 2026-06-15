package com.ordenes.micro3.controller;

import com.ordenes.micro3.model.Orden;
import com.ordenes.micro3.service.OrdenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/ordenes")
public class OrdenController {

    @Autowired
    private OrdenService service;

    @GetMapping
    public List<Orden> listar() {
        return service.listarTodas();
    }

    @PostMapping
    public ResponseEntity<Orden> crearOrden(@RequestBody Orden orden) {
        Orden nuevaOrden = service.guardarOrden(orden);
        return new ResponseEntity<>(nuevaOrden, HttpStatus.CREATED);
    
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarOrden(@PathVariable Long id) {
        service.eliminarOrden(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Devuelve un estado 204 (Éxito sin contenido)
    }

    @PutMapping("/{id}")
    public ResponseEntity<Orden> actualizarOrden(@PathVariable Long id, @RequestBody Orden orden) {
        Orden ordenActualizada = service.actualizarOrden(id, orden);
        if (ordenActualizada != null) {
            return new ResponseEntity<>(ordenActualizada, HttpStatus.OK); // 200 OK
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404 Si no existe
        }
    }

}
