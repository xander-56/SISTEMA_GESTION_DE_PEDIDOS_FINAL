package com.gestipedidos.model;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {
    
    private Cliente cliente;
    private Pedido pedido;
    
    @BeforeEach
    void setUp() {
        cliente = new Cliente("C001", "Juan", "juan@mail.com", "Calle 1", "España", 1, false);
        pedido = new Pedido("P001", cliente);
    }
    
    @Test
    @DisplayName("Crear pedido con cliente válido")
    void testCrearPedido() {
        assertNotNull(pedido);
        assertEquals(cliente, pedido.getCliente());
    }
    
    @Test
    @DisplayName("Excepción con cliente null")
    void testClienteNull() {
        assertThrows(IllegalArgumentException.class, () -> new Pedido("P002", null));
    }
    
    @ParameterizedTest
    @CsvSource({
    "50, 5, 50.0, España",      
    "100, 10, 105.0, Francia",   
    "200, 0, 205.0, Italia"      
})
    @DisplayName("Calcular total con diferentes productos físicos")
    void testCalcularTotalFisico(double precio, double peso, double esperado, String zona) {
        ProductoFisico pf = new ProductoFisico("P001", "Producto", precio, peso, zona);
        pedido.agregarProducto(pf);
        assertEquals(esperado, pedido.calcularTotal(), 0.01);
    }
    
    @Test
    @DisplayName("Pedido vacío debe dar cero")
    void testPedidoVacio() {
        assertEquals(0.0, pedido.calcularTotal());
    }
    
    @Test
    @DisplayName("Excepción al agregar producto null")
    void testProductoNull() {
        assertThrows(IllegalArgumentException.class, () -> pedido.agregarProducto(null));
    }
}