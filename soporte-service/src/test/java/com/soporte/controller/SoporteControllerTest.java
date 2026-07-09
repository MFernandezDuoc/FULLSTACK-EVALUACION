package com.soporte.controller;

import com.soporte.model.SopHistorial;
import com.soporte.model.SopTicket;
import com.soporte.service.SoporteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@DisplayName("SoporteController Tests")
public class SoporteControllerTest {

    @Mock
    private SoporteService soporteService;

    @InjectMocks
    private SoporteController controller;

    private SopTicket ticket;
    private SopHistorial historial;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        ticket = new SopTicket();
        ticket.setId(1L);
        ticket.setClienteId(100L);
        ticket.setAsunto("Problema de acceso");
        ticket.setDescripcion("No puedo acceder a mi cuenta");
        ticket.setPrioridad("ALTA");
        ticket.setEstado("ABIERTO");
        ticket.setFechaCreacion(LocalDateTime.now());

        historial = new SopHistorial();
        historial.setId(1L);
        historial.setMensaje("Ticket creado");
        historial.setFecha(LocalDateTime.now());
        historial.setTicket(ticket);
    }

    @Test
    @DisplayName("Obtener todos los tickets")
    public void testObtenerTodos() {
        SopTicket ticket2 = new SopTicket();
        ticket2.setId(2L);
        ticket2.setClienteId(101L);
        ticket2.setAsunto("Otro problema");

        List<SopTicket> tickets = Arrays.asList(ticket, ticket2);
        when(soporteService.findAllTickets()).thenReturn(tickets);

        List<SopTicket> resultado = controller.obtenerTodos();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("Problema de acceso", resultado.get(0).getAsunto());
    }

    @Test
    @DisplayName("Crear ticket exitoso")
    public void testCreateTicketExitoso() {
        when(soporteService.saveTicket(any(SopTicket.class))).thenReturn(ticket);

        ResponseEntity<SopTicket> respuesta = controller.crearTicket(ticket);

        assertNotNull(respuesta);
        assertEquals(201, respuesta.getStatusCode().value());
        assertEquals("Problema de acceso", respuesta.getBody().getAsunto());
    }

    @Test
    @DisplayName("Obtener tickets por cliente")
    public void testObtenerPorCliente() {
        SopTicket ticket2 = new SopTicket();
        ticket2.setId(2L);
        ticket2.setClienteId(100L);
        ticket2.setAsunto("Segundo ticket");

        List<SopTicket> tickets = Arrays.asList(ticket, ticket2);
        when(soporteService.findTicketsByClienteId(100L)).thenReturn(tickets);

        List<SopTicket> resultado = controller.obtenerPorCliente(100L);

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertTrue(resultado.stream().allMatch(t -> t.getClienteId().equals(100L)));
    }

    @Test
    @DisplayName("Obtener tickets por cliente sin resultados")
    public void testObtenerPorClienteSinTickets() {
        when(soporteService.findTicketsByClienteId(999L)).thenReturn(Arrays.asList());

        List<SopTicket> resultado = controller.obtenerPorCliente(999L);

        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
    }

    @Test
    @DisplayName("Obtener ticket por ID exitoso")
    public void testObtenerPorIdExitoso() {
        when(soporteService.findTicketById(1L)).thenReturn(Optional.of(ticket));

        ResponseEntity<SopTicket> respuesta = controller.obtenerPorId(1L);

        assertTrue(respuesta.hasBody());
        assertEquals("Problema de acceso", respuesta.getBody().getAsunto());
    }

    @Test
    @DisplayName("Obtener ticket por ID no encontrado")
    public void testObtenerPorIdNoEncontrado() {
        when(soporteService.findTicketById(999L)).thenReturn(Optional.empty());

        ResponseEntity<SopTicket> respuesta = controller.obtenerPorId(999L);

        assertEquals(404, respuesta.getStatusCode().value());
    }

    @Test
    @DisplayName("Agregar historial exitoso")
    public void testAgregarHistorialExitoso() {
        when(soporteService.addHistorial(eq(1L), any(SopHistorial.class))).thenReturn(Optional.of(historial));

        ResponseEntity<?> respuesta = controller.agregarHistorial(1L, historial);

        assertTrue(respuesta.hasBody());
        assertEquals(201, respuesta.getStatusCode().value());
    }

    @Test
    @DisplayName("Agregar historial cuando ticket no existe")
    public void testAgregarHistorialTicketNoExiste() {
        when(soporteService.addHistorial(eq(999L), any(SopHistorial.class))).thenReturn(Optional.empty());

        ResponseEntity<?> respuesta = controller.agregarHistorial(999L, historial);

        assertEquals(404, respuesta.getStatusCode().value());
    }

    @Test
    @DisplayName("Obtener historial del ticket")
    public void testObtenerHistorial() {
        SopHistorial historial2 = new SopHistorial();
        historial2.setId(2L);
        historial2.setMensaje("Ticket actualizado");
        historial2.setFecha(LocalDateTime.now());

        List<SopHistorial> historiales = Arrays.asList(historial, historial2);
        when(soporteService.findHistorialByTicketId(1L)).thenReturn(historiales);

        List<SopHistorial> resultado = controller.obtenerHistorial(1L);

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("Ticket creado", resultado.get(0).getMensaje());
    }

    @Test
    @DisplayName("Obtener historial vacío")
    public void testObtenerHistorialVacio() {
        when(soporteService.findHistorialByTicketId(999L)).thenReturn(Arrays.asList());

        List<SopHistorial> resultado = controller.obtenerHistorial(999L);

        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
    }
}