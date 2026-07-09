package com.soporte.controller;

import com.soporte.model.SopHistorial;
import com.soporte.model.SopTicket;
import com.soporte.service.SoporteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/soporte")
public class SoporteController {

    @Autowired
    private SoporteService soporteService;

    @GetMapping("/tickets")
    public List<SopTicket> obtenerTodos() {
        return soporteService.findAllTickets();
    }

    @PostMapping("/tickets")
    public ResponseEntity<SopTicket> crearTicket(@Valid @RequestBody SopTicket ticket) {
        SopTicket guardado = soporteService.saveTicket(ticket);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @GetMapping("/tickets/cliente/{clienteId}")
    public List<SopTicket> obtenerPorCliente(@PathVariable Long clienteId) {
        return soporteService.findTicketsByClienteId(clienteId);
    }

    @GetMapping("/tickets/{id}")
    public ResponseEntity<SopTicket> obtenerPorId(@PathVariable Long id) {
        return soporteService.findTicketById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/tickets/{ticketId}/historial")
    public ResponseEntity<?> agregarHistorial(@PathVariable Long ticketId, @Valid @RequestBody SopHistorial historial) {
        java.util.Optional<SopHistorial> resultado = soporteService.addHistorial(ticketId, historial);
        
        if (resultado.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(resultado.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("{\"error\": \"El ticket no existe.\"}");
        }
    }

    @GetMapping("/tickets/{ticketId}/historial")
    public List<SopHistorial> obtenerHistorial(@PathVariable Long ticketId) {
        return soporteService.findHistorialByTicketId(ticketId);
    }
}