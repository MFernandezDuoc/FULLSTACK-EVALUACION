package com.tienda.controller;

import com.tienda.model.Producto;
import com.tienda.service.ProductoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProductoControllerTest {

    @Mock
    private ProductoService productoService;

    @InjectMocks
    private ProductoController productoController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(productoController).build();
    }

    @Test
    void listarProductos_debeRetornarLista() throws Exception {
        Producto producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Monitor");
        producto.setPrecio(150.0);
        producto.setCantidad(8);

        given(productoService.listarTodos()).willReturn(List.of(producto));

        mockMvc.perform(get("/api/productos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].nombre").value("Monitor"))
                .andExpect(jsonPath("$[0].precio").value(150.0))
                .andExpect(jsonPath("$[0].cantidad").value(8));

        verify(productoService).listarTodos();
    }

    @Test
    void obtenerPorId_debeRetornarProducto() throws Exception {
        Producto producto = new Producto();
        producto.setId(2L);
        producto.setNombre("Auriculares");
        producto.setPrecio(85.0);
        producto.setCantidad(12);

        given(productoService.buscarPorId(2L)).willReturn(producto);

        mockMvc.perform(get("/api/productos/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.nombre").value("Auriculares"));

        verify(productoService).buscarPorId(2L);
    }

    @Test
    void crearProducto_debeRetornarCreated() throws Exception {
        Producto guardado = new Producto();
        guardado.setId(3L);
        guardado.setNombre("Teclado");
        guardado.setPrecio(50.0);
        guardado.setCantidad(20);

        given(productoService.guardarProducto(any(Producto.class))).willReturn(guardado);

        String nuevoJson = "{\"nombre\":\"Teclado\",\"precio\":50.0,\"cantidad\":20}";

        mockMvc.perform(post("/api/productos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(nuevoJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(3))
                .andExpect(jsonPath("$.nombre").value("Teclado"));

        verify(productoService).guardarProducto(any(Producto.class));
    }

    @Test
    void actualizarProducto_debeRetornarOk() throws Exception {
        Producto actualizado = new Producto();
        actualizado.setId(4L);
        actualizado.setNombre("Teclado Retro");
        actualizado.setPrecio(60.0);
        actualizado.setCantidad(25);

        String cambiosJson = "{\"nombre\":\"Teclado Retro\",\"precio\":60.0,\"cantidad\":25}";

        given(productoService.actualizarProducto(eq(4L), any(Producto.class))).willReturn(actualizado);

        mockMvc.perform(put("/api/productos/4")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(cambiosJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(4))
                .andExpect(jsonPath("$.nombre").value("Teclado Retro"));

        verify(productoService).actualizarProducto(eq(4L), any(Producto.class));
    }

    @Test
    void eliminarProducto_debeRetornarNoContent() throws Exception {
        mockMvc.perform(delete("/api/productos/5"))
                .andExpect(status().isNoContent());

        verify(productoService).deleteProducto(5L);
    }

   
    @Test
    void obtenerPorId_noExiste_debeRetornarOkVacio() throws Exception {
        
        given(productoService.buscarPorId(99L)).willReturn(null);

        mockMvc.perform(get("/api/productos/99"))
                .andExpect(status().isOk())
                .andExpect(content().string(""));
        verify(productoService).buscarPorId(99L);
    }

    @Test
    void actualizarProducto_noExiste_debeRetornarNotFound() throws Exception {
        String cambiosJson = "{\"nombre\":\"Falso\",\"precio\":10.0,\"cantidad\":1}";

        
        given(productoService.actualizarProducto(eq(99L), any(Producto.class))).willReturn(null);

        mockMvc.perform(put("/api/productos/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(cambiosJson))
                .andExpect(status().isNotFound()); // Valida el 404 cuando el producto no existe

        verify(productoService).actualizarProducto(eq(99L), any(Producto.class));
    }
}