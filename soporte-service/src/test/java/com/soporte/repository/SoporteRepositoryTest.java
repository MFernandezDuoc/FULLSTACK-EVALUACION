package com.soporte.repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("SoporteRepository Tests")
public class SoporteRepositoryTest {

    @Test
    @DisplayName("Interfaz SopTicketRepository definida correctamente")
    public void testSopTicketRepositoryExists() {
        assertNotNull(SopTicketRepository.class);
        assertTrue(SopTicketRepository.class.isInterface());
    }

    @Test
    @DisplayName("Interfaz SopHistorialRepository definida correctamente")
    public void testSopHistorialRepositoryExists() {
        assertNotNull(SopHistorialRepository.class);
        assertTrue(SopHistorialRepository.class.isInterface());
    }
}