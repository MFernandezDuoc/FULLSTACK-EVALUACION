package com.soporte;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@DisplayName("SoporteServiceApplication Tests")
public class SoporteServiceApplicationTests {

    @Test
    @DisplayName("Clase SoporteServiceApplication existe")
    public void testApplicationClassExists() {
        assertNotNull(SoporteServiceApplication.class);
    }
}
