package com.cupones.cupones_service;

import com.cupones.cupones_service.model.Cupon;
import com.cupones.cupones_service.repository.CuponRepository;
import com.cupones.cupones_service.service.CuponService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CuponServiceTest {

    @Mock
    private CuponRepository cuponRepository;

    @InjectMocks
    private CuponService cuponService;

    private Cupon cuponMock;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cuponMock = new Cupon(1L, "FOFIRULI2026", 15, LocalDate.now().plusMonths(1), true, new ArrayList<>());
    }

    @Test
    void testGuardarCupon() {
        when(cuponRepository.save(any(Cupon.class))).thenReturn(cuponMock);

        Cupon resultado = cuponService.save(cuponMock);

        assertNotNull(resultado);
        assertEquals("FOFIRULI2026", resultado.getCodigo());
        assertEquals(15, resultado.getDescuentoPorcentaje());
        verify(cuponRepository, times(1)).save(cuponMock);
    }

    @Test
    void testBuscarPorIdExistente() {
        when(cuponRepository.findById(1L)).thenReturn(Optional.of(cuponMock));

        Optional<Cupon> resultado = cuponService.findById(1L);

        assertTrue(resultado.isPresent());
        assertEquals(true, resultado.get().getActivo());
    }

    @Test
    void testBuscarPorCodigo() {
        when(cuponRepository.findByCodigo("FOFIRULI2026")).thenReturn(Optional.of(cuponMock));

        Optional<Cupon> resultado = cuponService.findByCodigo("FOFIRULI2026");

        assertTrue(resultado.isPresent());
        assertEquals("FOFIRULI2026", resultado.get().getCodigo());
    }

    @Test
    void testEliminarCuponExitoso() {
        when(cuponRepository.findById(1L)).thenReturn(Optional.of(cuponMock));
        doNothing().when(cuponRepository).delete(cuponMock);

        boolean eliminado = cuponService.delete(1L);

        assertTrue(eliminado);
        verify(cuponRepository, times(1)).delete(cuponMock);
    }
}