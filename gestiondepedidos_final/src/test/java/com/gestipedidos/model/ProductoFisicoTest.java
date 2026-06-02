package com.gestipedidos.model;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;


class ProductoFisicoTest {
    
    private ProductoFisico productoFisico;
    
    @BeforeEach
    void setUp() {
        productoFisico = new ProductoFisico("F001", "Mesa de Oficina", 150.0, 
                                            10.0, "España");
    }
    
    
    @Test
    @DisplayName("Crear producto físico válido")
    void testCrearProductoFisicoValido() {
        assertAll("Producto Físico",
            () -> assertEquals("F001", productoFisico.getId()),
            () -> assertEquals("Mesa de Oficina", productoFisico.getNombre()),
            () -> assertEquals(150.0, productoFisico.getPrecioBase()),
            () -> assertEquals(10.0, productoFisico.getPeso()),
            () -> assertEquals("España", productoFisico.getZonaEnvio())
        );
    }
    
    
    @Test
    @DisplayName("Coste de envío a España es 0€")
    void testCosteEnvioEspana() {
        productoFisico.setZonaEnvio("España");
        assertEquals(0.0, productoFisico.calcularCosteEnvio());
    }
    
    @Test
    @DisplayName("Coste de envío a Francia es 5€")
    void testCosteEnvioFrancia() {
        productoFisico.setZonaEnvio("Francia");
        assertEquals(5.0, productoFisico.calcularCosteEnvio());
    }
    
    @Test
    @DisplayName("Coste de envío a Italia es 5€")
    void testCosteEnvioItalia() {
        productoFisico.setZonaEnvio("Italia");
        assertEquals(5.0, productoFisico.calcularCosteEnvio());
    }
    
    @Test
    @DisplayName("Coste de envío a Portugal es 5€")
    void testCosteEnvioPortugal() {
        productoFisico.setZonaEnvio("Portugal");
        assertEquals(5.0, productoFisico.calcularCosteEnvio());
    }
    
    @Test
    @DisplayName("Coste de envío a resto del mundo es 10€")
    void testCosteEnvioResto() {
        productoFisico.setZonaEnvio("USA");
        assertEquals(10.0, productoFisico.calcularCosteEnvio());
        
        productoFisico.setZonaEnvio("Alemania");
        assertEquals(10.0, productoFisico.calcularCosteEnvio());
        
        productoFisico.setZonaEnvio("Japón");
        assertEquals(10.0, productoFisico.calcularCosteEnvio());
    }
    
    @ParameterizedTest
    @CsvSource({
        "España, 0.0",
        "españa, 0.0", 
        "ESPAÑA, 0.0",  
        "Francia, 5.0",
        "Italia, 5.0",
        "Portugal, 5.0",
        "Alemania, 10.0",
        "Reino Unido, 10.0",
        "USA, 10.0"
    })
    @DisplayName("Coste de envío según zona (case insensitive)")
    void testCosteEnvioParametrizado(String zona, double costeEsperado) {
        productoFisico.setZonaEnvio(zona);
        assertEquals(costeEsperado, productoFisico.calcularCosteEnvio());
    }
    
    
    @Test
    @DisplayName("Calcular precio final producto España (sin envío)")
    void testCalcularPrecioFinalEspana() {
        productoFisico.setZonaEnvio("España");
        double esperado = 150.0 + 0.0; // 150€
        assertEquals(esperado, productoFisico.calcularPrecioFinal(), 0.01);
    }
    
    @Test
    @DisplayName("Calcular precio final producto Francia (con envío 5€)")
    void testCalcularPrecioFinalFrancia() {
        productoFisico.setZonaEnvio("Francia");
        double esperado = 150.0 + 5.0; // 155€
        assertEquals(esperado, productoFisico.calcularPrecioFinal(), 0.01);
    }
    
    @ParameterizedTest
    @CsvSource({
        "España, 100.0, 10.0, 100.0",
        "Francia, 100.0, 10.0, 105.0",
        "Italia, 200.0, 15.0, 205.0",
        "USA, 50.0, 5.0, 60.0",
        "España, 75.5, 8.0, 75.5"
    })
    @DisplayName("Calcular precio final con diferentes zonas y precios")
    void testCalcularPrecioFinalParametrizado(String zona, double precioBase, 
                                               double peso, double esperado) {
        ProductoFisico pf = new ProductoFisico("F002", "Producto", precioBase, peso, zona);
        assertEquals(esperado, pf.calcularPrecioFinal(), 0.01);
    }
    
    @Test
    @DisplayName("Precio final siempre positivo")
    void testPrecioFinalPositivo() {
        assertTrue(productoFisico.calcularPrecioFinal() > 0);
    }
    
    
    @Test
    @DisplayName("Excepción con peso negativo")
    void testPesoNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProductoFisico("F003", "Silla", 100.0, -5.0, "España");
        });
    }
    
    @Test
    @DisplayName("Excepción con precio base negativo")
    void testPrecioBaseNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProductoFisico("F004", "Silla", -100.0, 5.0, "España");
        });
    }
    
    @Test
    @DisplayName("Excepción con nombre vacío")
    void testNombreVacio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProductoFisico("F005", "", 100.0, 5.0, "España");
        });
    }
    
    @Test
    @DisplayName("Excepción con nombre null")
    void testNombreNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProductoFisico("F006", null, 100.0, 5.0, "España");
        });
    }
    
    
    @Test
    @DisplayName("Modificar zona de envío correctamente")
    void testModificarZonaEnvio() {
        productoFisico.setZonaEnvio("Francia");
        assertEquals("Francia", productoFisico.getZonaEnvio());
        assertEquals(155.0, productoFisico.calcularPrecioFinal(), 0.01);
    }
    
    @Test
    @DisplayName("Modificar peso correctamente")
    void testModificarPeso() {
        productoFisico.setPeso(20.0);
        assertEquals(20.0, productoFisico.getPeso());
    }
    
    @Test
    @DisplayName("Excepción al modificar peso negativo")
    void testSetPesoNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            productoFisico.setPeso(-3.0);
        });
    }
    
    
    @Test
    @DisplayName("Dos productos físicos diferentes tienen precios distintos")
    void testCompararProductosDiferentes() {
        ProductoFisico pf1 = new ProductoFisico("F010", "Mesa", 100.0, 10.0, "España");
        ProductoFisico pf2 = new ProductoFisico("F011", "Silla", 50.0, 5.0, "Francia");
        
        assertNotEquals(pf1.calcularPrecioFinal(), pf2.calcularPrecioFinal());
    }
    
    
    @Test
    @DisplayName("toString muestra información correcta")
    void testToString() {
        productoFisico.setZonaEnvio("España");
        String resultado = productoFisico.toString();
        assertTrue(resultado.contains("Mesa de Oficina"));
        assertTrue(resultado.contains("Físico"));
        assertTrue(resultado.contains("150.0€"));
        assertTrue(resultado.contains("Envío: 0.0€"));
    }
    
    @Test
    @DisplayName("toString con envío a Francia muestra coste")
    void testToStringConEnvio() {
        productoFisico.setZonaEnvio("Francia");
        String resultado = productoFisico.toString();
        assertTrue(resultado.contains("Envío: 5.0€"));
    }

    @Test
@DisplayName("Test getters y setters de ProductoFisico para mejorar cobertura")
void testGettersYSetters() {
    ProductoFisico pf = new ProductoFisico("F999", "ProductoTest", 100.0, 2.0, "España");
    
    pf.setId("F999_MOD");
    assertEquals("F999_MOD", pf.getId());
    
    pf.setNombre("Nuevo Nombre");
    assertEquals("Nuevo Nombre", pf.getNombre());
    
    pf.setPrecioBase(200.0);
    assertEquals(200.0, pf.getPrecioBase());
    
    pf.setZonaEnvio("Francia");
    assertEquals("Francia", pf.getZonaEnvio());
    
    pf.setPeso(5.0);
    assertEquals(5.0, pf.getPeso());
}
}
