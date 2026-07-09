package com.cupones.cupones_service.controller;

import com.cupones.cupones_service.model.Cupon;
import com.cupones.cupones_service.service.CuponService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cupones")
public class CuponController {

    @Autowired
    private CuponService cuponService;

    @GetMapping
    public List<Cupon> getAllCupones() {
        return cuponService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cupon> getCuponById(@PathVariable Long id) {
        return cuponService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Cupon> createCupon(@Valid @RequestBody Cupon cupon) {
        Cupon nuevoCupon = cuponService.save(cupon);
        return new ResponseEntity<>(nuevoCupon, HttpStatus.CREATED);
    }

    @GetMapping("/validar/{codigo}")
    public ResponseEntity<Cupon> validarCupon(@PathVariable String codigo) {
        return cuponService.findByCodigo(codigo)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cupon> updateCupon(@PathVariable Long id, @Valid @RequestBody Cupon cuponDetails) {
        return cuponService.update(id, cuponDetails)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCupon(@PathVariable Long id) {
        if (cuponService.delete(id)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.notFound().build();
    }
}