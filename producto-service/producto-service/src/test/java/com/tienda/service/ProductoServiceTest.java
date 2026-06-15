package com.tienda.service;

import com.tienda.model.Producto;
import com.tienda.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    private Producto producto1;
    private Producto producto2;

    @BeforeEach
    void setUp() {
        producto1 = new Producto();
        producto1.setId(1L);
        producto1.setNombre("Teclado");
        producto1.setPrecio(45.0);
        producto1.setCantidad(10);

        producto2 = new Producto();
        producto2.setId(2L);
        producto2.setNombre("Mouse");
        producto2.setPrecio(25.0);
        producto2.setCantidad(5);
    }

    @Test
    void listarTodos_debeRetornarListaDeProductos() {
        when(productoRepository.findAll()).thenReturn(List.of(producto1, producto2));

        List<Producto> resultado = productoService.listarTodos();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("Teclado", resultado.get(0).getNombre());
        verify(productoRepository, times(1)).findAll();
    }

    @Test
    void guardarProducto_debeGuardarYDevolverProducto() {
        when(productoRepository.save(producto1)).thenReturn(producto1);

        Producto guardado = productoService.guardarProducto(producto1);

        assertNotNull(guardado);
        assertEquals(producto1.getNombre(), guardado.getNombre());
        verify(productoRepository).save(producto1);
    }

    @Test
    void buscarPorId_productoExistente_debeDevolverProducto() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto1));

        Producto resultado = productoService.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        verify(productoRepository).findById(1L);
    }

    @Test
    void buscarPorId_productoNoExistente_debeDevolverNull() {
        when(productoRepository.findById(999L)).thenReturn(Optional.empty());

        Producto resultado = productoService.buscarPorId(999L);

        assertNull(resultado);
        verify(productoRepository).findById(999L);
    }

    @Test
    void actualizarProducto_productoExistente_debeActualizarCampos() {
        Producto cambios = new Producto();
        cambios.setNombre("Teclado Mecánico");
        cambios.setPrecio(55.0);
        cambios.setCantidad(15);

        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto1));
        when(productoRepository.save(any(Producto.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Producto actualizado = productoService.actualizarProducto(1L, cambios);

        assertNotNull(actualizado);
        assertEquals("Teclado Mecánico", actualizado.getNombre());
        assertEquals(55.0, actualizado.getPrecio());
        assertEquals(15, actualizado.getCantidad());

        verify(productoRepository).findById(1L);
        verify(productoRepository).save(producto1);
    }

    @Test
    void actualizarProducto_productoNoExistente_debeRetornarNull() {
        when(productoRepository.findById(2L)).thenReturn(Optional.empty());

        Producto cambios = new Producto();
        cambios.setNombre("Nuevo producto");

        Producto actualizado = productoService.actualizarProducto(2L, cambios);

        assertNull(actualizado);
        verify(productoRepository).findById(2L);
        verify(productoRepository, never()).save(any());
    }

    @Test
    void deleteProducto_debeInvocarDeleteById() {
        // En métodos void no es estrictamente necesario el doNothing(), basta con ejecutar e invocar verify
        productoService.deleteProducto(1L);

        verify(productoRepository, times(1)).deleteById(1L);
    }
}