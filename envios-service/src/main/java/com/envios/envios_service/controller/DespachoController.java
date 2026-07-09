package com.envios.envios_service.controller;

import com.envios.envios_service.model.Despacho;
import com.envios.envios_service.service.DespachoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/envios")
public class DespachoController {

    @Autowired
    private DespachoService despachoService;

    @GetMapping
    public List<Despacho> getAllDespachos() {
        return despachoService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Despacho> getDespachoById(@PathVariable Long id) {
        return despachoService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Despacho> createDespacho(@Valid @RequestBody Despacho despacho) {
        Despacho nuevoDespacho = despachoService.save(despacho);
        return new ResponseEntity<>(nuevoDespacho, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Despacho> updateDespacho(@PathVariable Long id, @Valid @RequestBody Despacho despachoDetails) {
        return despachoService.update(id, despachoDetails)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDespacho(@PathVariable Long id) {
        if (despachoService.delete(id)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.notFound().build();
    }
}