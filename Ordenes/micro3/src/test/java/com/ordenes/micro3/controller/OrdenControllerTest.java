package com.ordenes.micro3.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ordenes.micro3.model.Orden;
import com.ordenes.micro3.service.OrdenService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrdenController.class) // Indica a Spring que solo pruebe este controlador de manera aislada
public class OrdenControllerTest {

    @Autowired
    private MockMvc mockMvc; // Simulador de peticiones HTTP

    @MockBean
    private OrdenService ordenService; // Mockear la capa de servicio para no tocar la BD real

    @Autowired
    private ObjectMapper objectMapper; // Utilidad para transformar objetos Java a JSON

    private Orden ordenEjemplo;

    @BeforeEach
    void setUp() {
        // Inicializamos una orden ficticia para usar en las pruebas
        ordenEjemplo = new Orden();
        ordenEjemplo.setId(1L);
        ordenEjemplo.setClienteId(10L);
        ordenEjemplo.setProductoId(100L);
        ordenEjemplo.setCantidad(2);
    }

    // --- TEST 1: LISTAR TODAS LAS ÓRDENES ---
    @Test
    void testListarOrdenes_DebeRetornarListaYStatus200() throws Exception {
        // Configuración del mock: Cuando el servicio llame a listarTodas(), que devuelva una lista con nuestra orden
        List<Orden> lista = Arrays.asList(ordenEjemplo);
        Mockito.when(ordenService.listarTodas()).thenReturn(lista);

        // Ejecución de la petición HTTP simulada
        mockMvc.perform(get("/api/ordenes")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()) // Verifica que responda un 200 OK
                .andExpect(jsonPath("$[0].id").value(1L)) // Verifica que el id del primer elemento sea 1
                .andExpect(jsonPath("$[0].clienteId").value(10L));
    }

    // --- TEST 2: CREAR ORDEN EXITOSAMENTE (Caso Feliz) ---
    @Test
    void testCrearOrden_DebeRetornarOrdenCreadaYStatus201() throws Exception {
        // Cuando guarde cualquier orden, que devuelva nuestra orden de ejemplo con su ID asignado
        Mockito.when(ordenService.guardarOrden(Mockito.any(Orden.class))).thenReturn(ordenEjemplo);

        mockMvc.perform(post("/api/ordenes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(ordenEjemplo))) // Convierte el objeto a JSON String
                .andExpect(status().isCreated()) // Verifica que responda 201 CREATED
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.cantidad").value(2));
    }

    // --- TEST 3: ELIMINAR ORDEN ---
    @Test
    void testEliminarOrden_DebeRetornarStatus204() throws Exception {
        // Como el método del servicio es void, solo verificamos que no lance errores
        Mockito.doNothing().when(ordenService).eliminarOrden(1L);

        mockMvc.perform(delete("/api/ordenes/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent()); // Verifica que responda 204 NO CONTENT
    }

    // --- TEST 4: ACTUALIZAR ORDEN EXISTENTE ---
    @Test
    void testActualizarOrden_Existente_DebeRetornarOrdenYStatus200() throws Exception {
        Mockito.when(ordenService.actualizarOrden(Mockito.eq(1L), Mockito.any(Orden.class))).thenReturn(ordenEjemplo);

        mockMvc.perform(put("/api/ordenes/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(ordenEjemplo)))
                .andExpect(status().isOk()) // Verifica que responda 200 OK
                .andExpect(jsonPath("$.id").value(1L));
    }

    // --- TEST 5: ACTUALIZAR ORDEN QUE NO EXISTE (Caso Alternativo) ---
    @Test
    void testActualizarOrden_NoExistente_DebeRetornarStatus404() throws Exception {
        // Simulamos que el servicio devuelve null porque la orden no existe en la BD
        Mockito.when(ordenService.actualizarOrden(Mockito.eq(99L), Mockito.any(Orden.class))).thenReturn(null);

        mockMvc.perform(put("/api/ordenes/{id}", 99L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(ordenEjemplo)))
                .andExpect(status().isNotFound()); // Verifica que tu bloque 'else' responda el 404 NOT FOUND
    }
}