package com.gestipedidos.model;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;


class ClienteTest {
    
    private Cliente cliente;
    
    @BeforeEach
    void setUp() {
        cliente = new Cliente("C001", "Juan Pérez", "juan@email.com", 
                              "Calle Principal 123", "España", 3, false);
    }
        
    @Test
    @DisplayName("Crear cliente con datos válidos")
    void testCrearClienteValido() {
        assertAll("Cliente válido",
            () -> assertEquals("C001", cliente.getId()),
            () -> assertEquals("Juan Pérez", cliente.getNombre()),
            () -> assertEquals("juan@email.com", cliente.getEmail()),
            () -> assertEquals("Calle Principal 123", cliente.getDireccion()),
            () -> assertEquals("España", cliente.getPais()),
            () -> assertEquals(3, cliente.getAnosAntiguedad()),
            () -> assertFalse(cliente.isEsVip())
        );
    }
    
    
    @Test
    @DisplayName("Modificar todos los atributos del cliente")
    void testModificarCliente() {
        cliente.setId("C999");
        cliente.setNombre("María García");
        cliente.setEmail("maria@email.com");
        cliente.setDireccion("Avenida Central 456");
        cliente.setPais("Francia");
        cliente.setAnosAntiguedad(10);
        cliente.setEsVip(true);
        
        assertAll("Cliente modificado",
            () -> assertEquals("C999", cliente.getId()),
            () -> assertEquals("María García", cliente.getNombre()),
            () -> assertEquals("maria@email.com", cliente.getEmail()),
            () -> assertEquals("Avenida Central 456", cliente.getDireccion()),
            () -> assertEquals("Francia", cliente.getPais()),
            () -> assertEquals(10, cliente.getAnosAntiguedad()),
            () -> assertTrue(cliente.isEsVip())
        );
    }
    
    // ========== TESTS DE DESCUENTOS ==========
    
    @Test
    @DisplayName("Cliente normal sin descuento")
    void testDescuentoClienteNormal() {
        assertEquals(0.0, cliente.getPorcentajeDescuento());
    }
    
    @Test
    @DisplayName("Cliente VIP - 10% descuento")
    void testDescuentoClienteVip() {
        cliente.setEsVip(true);
        assertEquals(0.10, cliente.getPorcentajeDescuento());
    }
    
    @Test
    @DisplayName("Cliente con más de 5 años - 5% descuento")
    void testDescuentoPorAntiguedad() {
        cliente.setAnosAntiguedad(6);
        assertEquals(0.05, cliente.getPorcentajeDescuento());
    }
    
    @Test
    @DisplayName("Cliente VIP con más de 5 años - 15% descuento (máximo)")
    void testDescuentoVipYAntiguedad() {
        cliente.setEsVip(true);
        cliente.setAnosAntiguedad(6);
        assertEquals(0.15, cliente.getPorcentajeDescuento()); // 10% + 5% = 15%
    }
    
    @Test
    @DisplayName("Cliente con antigüedad exactamente 5 años - sin descuento extra")
    void testDescuentoAntiguedadExacta5() {
        cliente.setAnosAntiguedad(5);
        assertEquals(0.0, cliente.getPorcentajeDescuento()); // 5 años NO da descuento (solo >5)
    }
    
    @ParameterizedTest
    @CsvSource({
        "0, false, 0.0",
        "1, false, 0.0",
        "5, false, 0.0",
        "6, false, 0.05",
        "10, false, 0.05",
        "0, true, 0.10",
        "3, true, 0.10",
        "6, true, 0.15",
        "20, true, 0.15"
    })
    @DisplayName("Combinaciones de antigüedad y VIP")
    void testDescuentoCombinaciones(int anosAntiguedad, boolean esVip, double esperado) {
        cliente.setAnosAntiguedad(anosAntiguedad);
        cliente.setEsVip(esVip);
        assertEquals(esperado, cliente.getPorcentajeDescuento(), 0.001);
    }
    
    
    @Test
    @DisplayName("Dos clientes diferentes no son iguales")
    void testClientesDiferentes() {
        Cliente cliente2 = new Cliente("C002", "Ana López", "ana@email.com", 
                                       "Calle 2", "Italia", 1, false);
        
        assertNotEquals(cliente.getId(), cliente2.getId());
        assertNotEquals(cliente.getNombre(), cliente2.getNombre());
        assertNotEquals(cliente.getEmail(), cliente2.getEmail());
    }
    
    
    @Test
    @DisplayName("toString no debe devolver null")
    void testToStringNotNull() {
        assertNotNull(cliente.toString());
        assertTrue(cliente.toString().contains("Juan Pérez"));
        assertTrue(cliente.toString().contains("juan@email.com"));
    }

    @Test
    @DisplayName("Test getters y setters de Cliente para mejorar cobertura")
    void testGettersYSetters() {
    Cliente c = new Cliente("C999", "Test", "test@test.com", "Dirección", "España", 1, false);
    
    c.setId("C888");
    assertEquals("C888", c.getId());
    
    c.setEmail("nuevo@email.com");
    assertEquals("nuevo@email.com", c.getEmail());
    
    c.setDireccion("Nueva Dirección");
    assertEquals("Nueva Dirección", c.getDireccion());
    
    c.setPais("Francia");
    assertEquals("Francia", c.getPais());
}
}