package com.proveedores.proveedores_service;

import com.proveedores.proveedores_service.controller.ProveedorController;
import com.proveedores.proveedores_service.model.Proveedor;
import com.proveedores.proveedores_service.repository.ProveedorRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

// Importaciones estáticas para acortar las funciones de MockMvc
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProveedorController.class)
public class ProveedorControllerTest {

    @Autowired
    private MockMvc mockMvc; // Simula el cliente haciendo peticiones HTTP

    @MockBean
    private ProveedorRepository proveedorRepository; // "Finge" ser la base de datos

    @Test
    public void testObtenerProveedores() throws Exception {
        // 1. Preparar los datos falsos
        Proveedor p1 = new Proveedor();
        p1.setIdProveedor(1L);
        p1.setRut("11.111.111-1");
        p1.setNombreEmpresa("Proveedor Test 1");

        // 2. Decirle al repositorio fingido qué debe responder
        Mockito.when(proveedorRepository.findAll()).thenReturn(Arrays.asList(p1));

        // 3. Ejecutar la prueba y verificar los Códigos de Estado (ResponseEntity)
        mockMvc.perform(get("/api/proveedores"))
                .andExpect(status().isOk()) // Esperamos un 200 OK
                .andExpect(jsonPath("$[0].nombreEmpresa").value("Proveedor Test 1"));
    }

    @Test
    public void testObtenerProveedorPorIdEncontrado() throws Exception {
        Proveedor p1 = new Proveedor();
        p1.setIdProveedor(1L);
        p1.setNombreEmpresa("Proveedor Encontrado");

        Mockito.when(proveedorRepository.findById(1L)).thenReturn(Optional.of(p1));

        mockMvc.perform(get("/api/proveedores/1"))
                .andExpect(status().isOk()) // Esperamos un 200 OK
                .andExpect(jsonPath("$.nombreEmpresa").value("Proveedor Encontrado"));
    }

    @Test
    public void testObtenerProveedorPorIdNoEncontrado() throws Exception {
        // Simulamos que la base de datos no encuentra nada
        Mockito.when(proveedorRepository.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/proveedores/99"))
                .andExpect(status().isNotFound()); // Esperamos un 404 Not Found gracias al ResponseEntity
    }

    @Test
    public void testCrearProveedor() throws Exception {
        Proveedor p1 = new Proveedor();
        p1.setIdProveedor(1L);
        p1.setRut("22.222.222-2");
        p1.setNombreEmpresa("Nuevo Proveedor");

        // Simulamos el guardado
        Mockito.when(proveedorRepository.save(Mockito.any(Proveedor.class))).thenReturn(p1);

        // JSON que enviaríamos en el Body
        String jsonBody = "{\"rut\":\"22.222.222-2\",\"nombreEmpresa\":\"Nuevo Proveedor\"}";

        mockMvc.perform(post("/api/proveedores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonBody))
                .andExpect(status().isCreated()) // Esperamos un 201 Created gracias al ResponseEntity
                .andExpect(jsonPath("$.nombreEmpresa").value("Nuevo Proveedor"));
    }
}