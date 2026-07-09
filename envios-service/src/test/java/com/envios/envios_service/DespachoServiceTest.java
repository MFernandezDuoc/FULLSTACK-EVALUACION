package com.envios.envios_service;

import com.envios.envios_service.model.Despacho;
import com.envios.envios_service.repository.DespachoRepository;
import com.envios.envios_service.service.DespachoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DespachoServiceTest {

    @Mock
    private DespachoRepository despachoRepository;

    @InjectMocks
    private DespachoService despachoService;

    private Despacho despachoMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        despachoMock = new Despacho(1L, "Av. Siempre Viva 742", "PREPARACION", new ArrayList<>());
    }

    @Test
    void testGuardarDespacho() {
        when(despachoRepository.save(any(Despacho.class))).thenReturn(despachoMock);

        Despacho resultado = despachoService.save(despachoMock);

        assertNotNull(resultado);
        assertEquals("Av. Siempre Viva 742", resultado.getDireccionDestino());
        assertEquals("PREPARACION", resultado.getEstado());
        verify(despachoRepository, times(1)).save(despachoMock);
    }

    @Test
    void testBuscarPorIdExistente() {
        when(despachoRepository.findById(1L)).thenReturn(Optional.of(despachoMock));

        Optional<Despacho> resultado = despachoService.findById(1L);

        assertTrue(resultado.isPresent());
        assertEquals("PREPARACION", resultado.get().getEstado());
    }

    @Test
    void testBuscarPorIdNoExistente() {
        when(despachoRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Despacho> resultado = despachoService.findById(99L);

        assertFalse(resultado.isPresent());
    }

    @Test
    void testEliminarDespachoExitoso() {
        when(despachoRepository.findById(1L)).thenReturn(Optional.of(despachoMock));
        doNothing().when(despachoRepository).delete(despachoMock);

        boolean eliminado = despachoService.delete(1L);

        assertTrue(eliminado);
        verify(despachoRepository, times(1)).delete(despachoMock);
    }
}