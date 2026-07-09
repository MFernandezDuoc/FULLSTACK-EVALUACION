package com.proveedores.proveedores_service.controller;

import com.proveedores.proveedores_service.model.ContactoProveedor;
import com.proveedores.proveedores_service.model.Proveedor;
import com.proveedores.proveedores_service.repository.ProveedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {

    @Autowired
    private ProveedorRepository proveedorRepository;

    
    @GetMapping
    public ResponseEntity<List<Proveedor>> obtenerProveedores() {
        List<Proveedor> proveedores = proveedorRepository.findAll();
        if (proveedores.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
        }
        return new ResponseEntity<>(proveedores, HttpStatus.OK); 
    }

    
    @PostMapping
    public ResponseEntity<Proveedor> crearProveedor(@RequestBody Proveedor proveedor) {
        try {
            if (proveedor.getContactos() != null) {
                for (ContactoProveedor contacto : proveedor.getContactos()) {
                    contacto.setProveedor(proveedor);
                }
            }
            Proveedor nuevoProveedor = proveedorRepository.save(proveedor);
            return new ResponseEntity<>(nuevoProveedor, HttpStatus.CREATED); 
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR); 
        }
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Proveedor> obtenerProveedorPorId(@PathVariable Long id) {
        Optional<Proveedor> proveedorData = proveedorRepository.findById(id);

        if (proveedorData.isPresent()) {
            return new ResponseEntity<>(proveedorData.get(), HttpStatus.OK); 
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); 
        }
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarProveedor(@PathVariable Long id) {
        return proveedorRepository.findById(id).map(proveedor -> {
            proveedorRepository.delete(proveedor);
            return ResponseEntity.ok("{\"mensaje\": \"Proveedor y sus contactos asociados se eliminaron con éxito.\"}");
        }).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("{\"error\": \"El proveedor con ID " + id + " no existe.\"}"));
    }
}