package com.ordenes.micro3.service;

import com.ordenes.micro3.model.Orden;
import com.ordenes.micro3.repository.OrdenRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class serviceTest {

    @Mock
    private OrdenRepository ordenRepository;

    @Mock
    private RestTemplate restTemplate; // 🌟 Mockeamos el RestTemplate para simular la red

    @InjectMocks
    private OrdenService ordenService;

    private Orden ordenEjemplo;

    @BeforeEach
    void setUp() {
        ordenEjemplo = new Orden();
        ordenEjemplo.setId(1L);
        ordenEjemplo.setClienteId(10L);
        ordenEjemplo.setProductoId(100L);
        ordenEjemplo.setCantidad(2);
        ordenEjemplo.setEstado("en proceso");
    }

    // --- TEST 1: LISTAR TODAS LAS ÓRDENES ---
    @Test
    void testListarTodas_DebeRetornarListaDeOrdenes() {
        Mockito.when(ordenRepository.findAll()).thenReturn(Arrays.asList(ordenEjemplo));

        List<Orden> resultado = ordenService.listarTodas();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        Mockito.verify(ordenRepository, Mockito.times(1)).findAll();
    }

    // --- TEST 2: GUARDAR ORDEN (CORREGIDO) ---
    @Test
    void testGuardarOrden_DebeRetornarOrdenGuardada() {
        // 1. Simulamos el éxito de la llamada a Clientes (puerto 8083)
        String urlCliente = "http://localhost:8083/api/clientes/10";
        Mockito.when(restTemplate.getForObject(urlCliente, Object.class)).thenReturn(new Object());

        // 2. Simulamos el éxito de la llamada a Productos (puerto 8082)
        String urlProducto = "http://localhost:8082/api/productos/100";
        Mockito.when(restTemplate.getForObject(urlProducto, Object.class)).thenReturn(new Object());

        // 3. Simulamos el guardado en base de datos
        Mockito.when(ordenRepository.save(Mockito.any(Orden.class))).thenReturn(ordenEjemplo);

        // Ejecución
        Orden resultado = ordenService.guardarOrden(ordenEjemplo);

        // Verificaciones
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("en proceso", resultado.getEstado());
        
        // Verificamos que se hicieron los flujos lógicos correctos
        Mockito.verify(restTemplate, Mockito.times(1)).getForObject(urlCliente, Object.class);
        Mockito.verify(restTemplate, Mockito.times(1)).getForObject(urlProducto, Object.class);
        Mockito.verify(ordenRepository, Mockito.times(1)).save(ordenEjemplo);
    }

    // --- TEST 3: ELIMINAR ORDEN ---
    @Test
    void testEliminarOrden_DebeLlamarAlRepository() {
        Mockito.doNothing().when(ordenRepository).deleteById(1L);

        ordenService.eliminarOrden(1L);

        Mockito.verify(ordenRepository, Mockito.times(1)).deleteById(1L);
    }

    // --- TEST 4: ACTUALIZAR ORDEN EXISTENTE ---
    @Test
    void testActualizarOrden_SiExiste_DebeModificarYGuardar() {
        Mockito.when(ordenRepository.findById(1L)).thenReturn(Optional.of(ordenEjemplo));
        Mockito.when(ordenRepository.save(Mockito.any(Orden.class))).thenReturn(ordenEjemplo);

        Orden datosNuevos = new Orden();
        datosNuevos.setCantidad(5);
        datosNuevos.setEstado("completado");

        Orden resultado = ordenService.actualizarOrden(1L, datosNuevos);

        assertNotNull(resultado);
        Mockito.verify(ordenRepository, Mockito.times(1)).findById(1L);
        Mockito.verify(ordenRepository, Mockito.times(1)).save(Mockito.any(Orden.class));
    }

    // --- TEST 5: ACTUALIZAR ORDEN INEXISTENTE ---
    @Test
    void testActualizarOrden_SiNoExiste_DebeRetornarNull() {
        Mockito.when(ordenRepository.findById(99L)).thenReturn(Optional.empty());

        Orden resultado = ordenService.actualizarOrden(99L, ordenEjemplo);

        assertNull(resultado);
        Mockito.verify(ordenRepository, Mockito.times(1)).findById(99L);
        Mockito.verify(ordenRepository, Mockito.never()).save(Mockito.any(Orden.class));
    }
}