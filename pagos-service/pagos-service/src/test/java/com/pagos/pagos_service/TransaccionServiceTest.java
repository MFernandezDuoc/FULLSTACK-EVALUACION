package com.pagos.pagos_service;

import com.pagos.pagos_service.model.Transaccion;
import com.pagos.pagos_service.repository.TransaccionRepository;
import com.pagos.pagos_service.service.TransaccionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TransaccionServiceTest {

    @Mock
    private TransaccionRepository transaccionRepository;

    @InjectMocks
    private TransaccionService transaccionService;

    private Transaccion transaccionMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
       
        transaccionMock = new Transaccion(1L, 2500.0, "APROBADO", new ArrayList<>());
    }

    @Test
    void testGuardarTransaccion() {
        
        when(transaccionRepository.save(any(Transaccion.class))).thenReturn(transaccionMock);

       
        Transaccion resultado = transaccionService.save(transaccionMock);

       
        assertNotNull(resultado);
        assertEquals(2500.0, resultado.getMonto());
        assertEquals("APROBADO", resultado.getEstado());
        verify(transaccionRepository, times(1)).save(transaccionMock);
    }

    @Test
    void testBuscarPorIdExistente() {
        when(transaccionRepository.findById(1L)).thenReturn(Optional.of(transaccionMock));

        Optional<Transaccion> resultado = transaccionService.findById(1L);

        assertTrue(resultado.isPresent());
        assertEquals("APROBADO", resultado.get().getEstado());
    }

    @Test
    void testBuscarPorIdNoExistente() {
        when(transaccionRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Transaccion> resultado = transaccionService.findById(99L);

        assertFalse(resultado.isPresent());
    }

    @Test
    void testEliminarTransaccionExitoso() {
        when(transaccionRepository.findById(1L)).thenReturn(Optional.of(transaccionMock));
        doNothing().when(transaccionRepository).delete(transaccionMock);

        boolean eliminado = transaccionService.delete(1L);

        assertTrue(eliminado);
        verify(transaccionRepository, times(1)).delete(transaccionMock);
    }
}