package com.inventario;

import com.inventario.controller.InventarioController;
import com.inventario.model.Inventario;
import com.inventario.repository.InventarioRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class InventarioControllerTest {

    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    @Mock
    private InventarioRepository repository; // Mockeamos el repositorio directo

    @InjectMocks
    private InventarioController controller;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void obtenerTodos_debeRetornarLista() throws Exception {
        Inventario inventario = new Inventario();
        inventario.setId(1L);
        inventario.setProductoId(1L);
        inventario.setCantidadDisponible(50);
        inventario.setBodegaUbicacion("Bodega Principal");

        when(repository.findAll()).thenReturn(List.of(inventario));

        mockMvc.perform(get("/api/inventario"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].cantidadDisponible").value(50))
                .andExpect(jsonPath("$[0].bodegaUbicacion").value("Bodega Principal"));
    }

    @Test
    void guardar_debeCrearInventario() throws Exception {
        Inventario inventario = new Inventario();
        inventario.setProductoId(2L);
        inventario.setCantidadDisponible(100);
        inventario.setBodegaUbicacion("Bodega Norte");

        // Mockeamos la respuesta del método save()
        when(repository.save(Mockito.any(Inventario.class))).thenReturn(inventario);

        mockMvc.perform(post("/api/inventario")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inventario)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cantidadDisponible").value(100))
                .andExpect(jsonPath("$.bodegaUbicacion").value("Bodega Norte"));
    }

    @Test
    void obtenerPorProducto_cuandoExiste_debeRetornarInventario() throws Exception {
        Inventario inventario = new Inventario();
        inventario.setId(1L);
        inventario.setProductoId(10L);
        inventario.setCantidadDisponible(15);

        when(repository.findByProductoId(10L)).thenReturn(Optional.of(inventario));

        mockMvc.perform(get("/api/inventario/producto/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productoId").value(10))
                .andExpect(jsonPath("$.cantidadDisponible").value(15));
    }
}