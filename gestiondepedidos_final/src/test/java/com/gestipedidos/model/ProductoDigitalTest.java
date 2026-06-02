package com.gestipedidos.model;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;


class ProductoDigitalTest {
    
    private ProductoDigital productoDigital;
    
    @BeforeEach
    void setUp() {
        productoDigital = new ProductoDigital("D001", "Software Pro", 100.0, 
                                              2.5, "Premium", "GENERAL");
    }
    
    
    @Test
    @DisplayName("Crear producto digital válido")
    void testCrearProductoDigitalValido() {
        assertAll("Producto Digital",
            () -> assertEquals("D001", productoDigital.getId()),
            () -> assertEquals("Software Pro", productoDigital.getNombre()),
            () -> assertEquals(100.0, productoDigital.getPrecioBase()),
            () -> assertEquals(2.5, productoDigital.getTamanioDescarga()),
            () -> assertEquals("Premium", productoDigital.getTipoLicencia()),
            () -> assertEquals("GENERAL", productoDigital.getTipoIVA())
        );
    }
    
    
    @Test
    @DisplayName("Calcular precio final con IVA GENERAL (21%)")
    void testCalcularPrecioFinalGeneral() {
        productoDigital.setTipoIVA("GENERAL");
        double esperado = 100.0 * 1.21; // 121€
        assertEquals(esperado, productoDigital.calcularPrecioFinal(), 0.01);
    }
    
    @Test
    @DisplayName("Calcular precio final con IVA REDUCIDO (10%)")
    void testCalcularPrecioFinalReducido() {
        productoDigital.setTipoIVA("REDUCIDO");
        double esperado = 100.0 * 1.10; // 110€
        assertEquals(esperado, productoDigital.calcularPrecioFinal(), 0.01);
    }
    
    @Test
    @DisplayName("Calcular precio final con IVA SUPER (4%)")
    void testCalcularPrecioFinalSuper() {
        productoDigital.setTipoIVA("SUPER");
        double esperado = 100.0 * 1.04; // 104€
        assertEquals(esperado, productoDigital.calcularPrecioFinal(), 0.01);
    }
    
    @ParameterizedTest
    @CsvSource({
        "GENERAL, 100, 121.0",
        "REDUCIDO, 100, 110.0",
        "SUPER, 100, 104.0",
        "GENERAL, 50, 60.5",
        "REDUCIDO, 200, 220.0",
        "SUPER, 75.5, 78.52"
    })
    @DisplayName("Calcular precio final con diferentes tipos de IVA y precios base")
    void testCalcularPrecioFinalParametrizado(String tipoIVA, double precioBase, double esperado) {
        ProductoDigital pd = new ProductoDigital("D002", "Producto", precioBase, 
                                                  1.0, "Estándar", tipoIVA);
        assertEquals(esperado, pd.calcularPrecioFinal(), 0.01);
    }
    
    @Test
    @DisplayName("Verificar que el precio final siempre es mayor al precio base")
    void testPrecioFinalMayorQueBase() {
        assertTrue(productoDigital.calcularPrecioFinal() > productoDigital.getPrecioBase());
    }
    
    
    @Test
    @DisplayName("Excepción con tamaño de descarga negativo")
    void testTamanioDescargaNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProductoDigital("D003", "Ebook", 30.0, -1.5, "Estándar", "GENERAL");
        });
    }
    
    @Test
    @DisplayName("Excepción con precio base negativo")
    void testPrecioBaseNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProductoDigital("D004", "Ebook", -100.0, 2.0, "Estándar", "GENERAL");
        });
    }
    
    @Test
    @DisplayName("Excepción con nombre vacío")
    void testNombreVacio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProductoDigital("D005", "", 100.0, 2.0, "Estándar", "GENERAL");
        });
    }
    
    @Test
    @DisplayName("Excepción con nombre null")
    void testNombreNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProductoDigital("D006", null, 100.0, 2.0, "Estándar", "GENERAL");
        });
    }
    
    
    @Test
    @DisplayName("Modificar tipo de IVA correctamente")
    void testModificarTipoIVA() {
        productoDigital.setTipoIVA("REDUCIDO");
        assertEquals("REDUCIDO", productoDigital.getTipoIVA());
        assertEquals(110.0, productoDigital.calcularPrecioFinal(), 0.01);
    }
    
    @Test
    @DisplayName("Modificar tamaño de descarga")
    void testModificarTamanioDescarga() {
        productoDigital.setTamanioDescarga(5.0);
        assertEquals(5.0, productoDigital.getTamanioDescarga());
    }
    
    @Test
    @DisplayName("Excepción al modificar tamaño negativo")
    void testSetTamanioNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            productoDigital.setTamanioDescarga(-3.0);
        });
    }
    
    
    @Test
    @DisplayName("toString muestra información correcta")
    void testToString() {
    String resultado = productoDigital.toString();
    String esperado = "Software Pro (Digital) - 121.0€ (IVA 21.0%)";
    assertEquals(esperado, resultado);
    }

    @Test
@DisplayName("Test getters y setters de ProductoDigital para mejorar cobertura")
void testGettersYSetters() {
    ProductoDigital pd = new ProductoDigital("D999", "ProductoTest", 100.0, 2.0, "Premium", "GENERAL");
    
    pd.setId("D999_MOD");
    assertEquals("D999_MOD", pd.getId());
    
    pd.setNombre("Nuevo Digital");
    assertEquals("Nuevo Digital", pd.getNombre());
    
    pd.setPrecioBase(150.0);
    assertEquals(150.0, pd.getPrecioBase());
    
    pd.setTipoLicencia("Estándar");
    assertEquals("Estándar", pd.getTipoLicencia());
    
    pd.setTipoIVA("REDUCIDO");
    assertEquals("REDUCIDO", pd.getTipoIVA());
}
}
