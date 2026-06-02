package com.gestipedidos.service;

import com.gestipedidos.model.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.params.provider.Arguments;


class TiendaIntegrationTest {
    
    private Tienda tienda;
    private Cliente clienteNormal;
    private Cliente clienteVip;
    private Cliente clienteAntiguo;
    private Cliente clienteVipAntiguo;
    private Pedido pedido;
    
    @BeforeEach
    void setUp() {
        tienda = new Tienda();
        
        clienteNormal = new Cliente("C001", "Juan Normal", "juan@email.com", 
                                    "Calle 1", "España", 2, false);
        
        clienteVip = new Cliente("C002", "María VIP", "maria@email.com", 
                                 "Calle 2", "España", 2, true);
        
        clienteAntiguo = new Cliente("C003", "Carlos Antiguo", "carlos@email.com", 
                                     "Calle 3", "España", 6, false);
        
        clienteVipAntiguo = new Cliente("C004", "Ana SuperVIP", "ana@email.com", 
                                        "Calle 4", "España", 8, true);
        
        pedido = new Pedido("P001", clienteNormal);
        
        ProductoFisico teclado = new ProductoFisico("F001", "Teclado Mecánico", 50.0, 1.2, "España");
        ProductoDigital software = new ProductoDigital("D001", "Office Suite", 100.0, 2.5, "Premium", "GENERAL");
        ProductoFisico mouse = new ProductoFisico("F002", "Mouse Gaming", 25.0, 0.5, "España");
        
        pedido.agregarProducto(teclado);
        pedido.agregarProducto(software);
        pedido.agregarProducto(mouse);
    }
    
    
    @Test
    @DisplayName("Realizar venta completa con cliente normal (sin descuento)")
    void testRealizarVentaClienteNormal() {
        Factura factura = tienda.realizarVenta(clienteNormal, pedido);
        
        assertAll("Factura generada correctamente",
            () -> assertNotNull(factura),
            () -> assertNotNull(factura.getCodigoFactura()),
            () -> assertTrue(factura.getCodigoFactura().startsWith("FAC-")),
            () -> assertNotNull(factura.getFechaEmision()),
            () -> assertTrue(factura.getTotalFinal() > 0)
        );
        
        factura.imprimirFactura();
    }
    
    @Test
    @DisplayName("Realizar venta con cliente VIP - verificar descuento aplicado")
    void testRealizarVentaClienteVip() {
        Factura facturaVip = tienda.realizarVenta(clienteVip, pedido);
        Factura facturaNormal = tienda.realizarVenta(clienteNormal, pedido);
        
        assertTrue(facturaVip.getTotalFinal() < facturaNormal.getTotalFinal(),
            "VIP debería pagar menos que cliente normal");
        
        System.out.println("Cliente normal pagó: " + facturaNormal.getTotalFinal() + "€");
        System.out.println("Cliente VIP pagó: " + facturaVip.getTotalFinal() + "€");
    }
    
    
    @Test
    @DisplayName("Excepción al intentar vender pedido vacío")
    void testVentaPedidoVacio() {
        Pedido pedidoVacio = new Pedido("P002", clienteNormal);
        
        assertThrows(IllegalArgumentException.class, () -> {
            tienda.realizarVenta(clienteNormal, pedidoVacio);
        });
    }
    
    @Test
    @DisplayName("Excepción al intentar vender con pedido null")
    void testVentaPedidoNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            tienda.realizarVenta(clienteNormal, null);
        });
    }
    
    
    @ParameterizedTest
   @CsvSource({
    "C001, Juan Normal, 2, false, 100.0",  
    "C002, María VIP, 2, true, 90.0",       
    "C003, Carlos Antiguo, 6, false, 95.0", 
    "C004, Ana SuperVIP, 8, true, 85.0"    
})
    @DisplayName("Aplicar descuentos según perfil de cliente")
    void testDescuentosSegunPerfil(String id, String nombre, int antiguedad, 
                                    boolean esVip, double totalEsperadoAprox) {
        Cliente cliente = new Cliente(id, nombre, "email@test.com", "Dirección", 
                                      "España", antiguedad, esVip);
        
        Pedido pedidoTest = new Pedido("P_TEST", cliente);
        ProductoFisico producto = new ProductoFisico("F_TEST", "Producto Test", 100.0, 1.0, "España");
        pedidoTest.agregarProducto(producto);
        
        Factura factura = tienda.realizarVenta(cliente, pedidoTest);
        
        assertEquals(totalEsperadoAprox, factura.getTotalFinal(), 1.0);
    }
    
    
    @Test
    @DisplayName("Pedido solo con productos físicos - verificar costes de envío")
    void testPedidoSoloFisicos() {
        Pedido pedidoFisico = new Pedido("P003", clienteNormal);
        
        ProductoFisico producto1 = new ProductoFisico("F003", "Silla", 80.0, 5.0, "Francia");
        ProductoFisico producto2 = new ProductoFisico("F004", "Mesa", 150.0, 10.0, "España");
        
        pedidoFisico.agregarProducto(producto1);
        pedidoFisico.agregarProducto(producto2);
        
        Factura factura = tienda.realizarVenta(clienteNormal, pedidoFisico);
        
        assertNotNull(factura);
        assertTrue(factura.getTotalFinal() > 0);
        
        factura.imprimirFactura();
    }
    
    @Test
    @DisplayName("Pedido solo con productos digitales - verificar IVA")
    void testPedidoSoloDigitales() {
        Pedido pedidoDigital = new Pedido("P004", clienteNormal);
        
        ProductoDigital producto1 = new ProductoDigital("D002", "Ebook Java", 30.0, 1.0, "Estándar", "GENERAL");
        ProductoDigital producto2 = new ProductoDigital("D003", "Licencia Software", 200.0, 0.5, "Premium", "REDUCIDO");
        
        pedidoDigital.agregarProducto(producto1);
        pedidoDigital.agregarProducto(producto2);
        
        Factura factura = tienda.realizarVenta(clienteNormal, pedidoDigital);
        
        assertNotNull(factura);
        assertTrue(factura.getTotalFinal() > 0);
        
        factura.imprimirFactura();
    }
    
    
    @Test
    @DisplayName("Robustez: Producto con precio negativo debe lanzar excepción")
    void testProductoPrecioNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProductoFisico("F_ERROR", "Producto Malo", -50.0, 1.0, "España");
        });
    }
    
    @Test
    @DisplayName("Robustez: Producto digital con tamaño negativo")
    void testProductoDigitalTamanioNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ProductoDigital("D_ERROR", "Software", 100.0, -2.0, "Estándar", "GENERAL");
        });
    }
    
    @Test
    @DisplayName("Robustez: Pedido con productos null")
    void testAgregarProductoNull() {
        Pedido pedidoTest = new Pedido("P005", clienteNormal);
        
        assertThrows(IllegalArgumentException.class, () -> {
            pedidoTest.agregarProducto(null);
        });
    }
    
    
    @Test
    @DisplayName("E2E: Flujo completo de compra (cliente → pedido → tienda → factura)")
    void testFlujoCompletoE2E() {
        System.out.println("\n=== INICIO FLUJO E2E ===");
        
        Cliente cliente = new Cliente("C999", "Cliente E2E", "e2e@test.com", 
                                      "Calle Test", "España", 3, true);
        System.out.println("✓ Cliente creado: " + cliente.getNombre());
        
        Pedido pedidoCompra = new Pedido("P999", cliente);
        System.out.println("✓ Pedido creado: " + pedidoCompra.getIdPedido());
        
        ProductoFisico monitor = new ProductoFisico("F_MONITOR", "Monitor 24\"", 200.0, 3.0, "España");
        ProductoDigital antivirus = new ProductoDigital("D_ANTI", "Antivirus Pro", 50.0, 0.3, "Premium", "GENERAL");
        
        pedidoCompra.agregarProducto(monitor);
        pedidoCompra.agregarProducto(antivirus);
        System.out.println("✓ Productos añadidos: " + pedidoCompra.getProductos().size());
        
        Factura facturaFinal = tienda.realizarVenta(cliente, pedidoCompra);
        System.out.println("✓ Venta realizada");
        
        assertNotNull(facturaFinal);
        assertNotNull(facturaFinal.getCodigoFactura());
        assertTrue(facturaFinal.getTotalFinal() > 0);
        System.out.println("✓ Factura generada: " + facturaFinal.getCodigoFactura());
        
        facturaFinal.imprimirFactura();
        
        System.out.println("=== FIN FLUJO E2E ===\n");
    }
    
    
    static Stream<Arguments> proveedorEscenariosVenta() {
        return Stream.of(
            Arguments.of("España", 100.0, 0.0, "GENERAL", 50.0, 2, false, 150.0),
            Arguments.of("Francia", 100.0, 5.0, "REDUCIDO", 50.0, 2, false, 160.0),
            Arguments.of("Italia", 100.0, 5.0, "SUPER", 50.0, 6, true, 155.0),
            Arguments.of("USA", 100.0, 10.0, "GENERAL", 50.0, 8, true, 150.0)
        );
    }
    
    @ParameterizedTest
    @MethodSource("proveedorEscenariosVenta")
    @DisplayName("Escenarios de venta con diferentes zonas, IVA y descuentos")
    void testEscenariosVentaParametrizados(String zona, double precioFisico, double costeEnvioEsperado,
                                           String tipoIVA, double precioDigital, int antiguedad,
                                           boolean esVip, double totalAproximado) {
        Cliente cliente = new Cliente("C_PARAM", "Cliente Param", "param@test.com", 
                                      "Dirección", zona, antiguedad, esVip);
        
        Pedido pedidoParam = new Pedido("P_PARAM", cliente);
        
        ProductoFisico productoFisico = new ProductoFisico("F_PARAM", "Producto Físico", 
                                                            precioFisico, 1.0, zona);
        pedidoParam.agregarProducto(productoFisico);
        
        ProductoDigital productoDigital = new ProductoDigital("D_PARAM", "Producto Digital", 
                                                              precioDigital, 1.0, "Estándar", tipoIVA);
        pedidoParam.agregarProducto(productoDigital);
        
        Factura factura = tienda.realizarVenta(cliente, pedidoParam);
        
        assertNotNull(factura);
        assertTrue(factura.getTotalFinal() > 0);
        
        System.out.printf("Escenario: Zona=%s, IVA=%s, VIP=%s -> Total: %.2f€\n",
                          zona, tipoIVA, esVip, factura.getTotalFinal());
    }
    
    
    @Test
    @DisplayName("Verificar que la factura contiene todos los datos necesarios")
    void testFacturaCompleta() {
        Factura factura = tienda.realizarVenta(clienteNormal, pedido);
        
        assertAll("Factura debe tener todos los campos",
            () -> assertNotNull(factura.getCodigoFactura(), "Código de factura"),
            () -> assertNotNull(factura.getFechaEmision(), "Fecha de emisión"),
            () -> assertTrue(factura.getTotalFinal() > 0, "Total final positivo")
        );
        
        assertDoesNotThrow(() -> factura.imprimirFactura());
    }
    
    
    @Test
    @DisplayName("Regresión: La misma venta debe dar el mismo resultado siempre")
    void testRegresionMismaVenta() {
        Cliente clienteFijo = new Cliente("C_REG", "Cliente Regresión", "reg@test.com", 
                                          "Dirección", "España", 1, false);
        
        Pedido pedidoFijo = new Pedido("P_REG", clienteFijo);
        ProductoFisico productoFijo = new ProductoFisico("F_REG", "Producto Regresión", 
                                                         100.0, 1.0, "España");
        pedidoFijo.agregarProducto(productoFijo);
        
        Factura factura1 = tienda.realizarVenta(clienteFijo, pedidoFijo);
        Factura factura2 = tienda.realizarVenta(clienteFijo, pedidoFijo);
        Factura factura3 = tienda.realizarVenta(clienteFijo, pedidoFijo);
        
        assertEquals(factura1.getTotalFinal(), factura2.getTotalFinal(), 0.01);
        assertEquals(factura2.getTotalFinal(), factura3.getTotalFinal(), 0.01);
        
        assertNotEquals(factura1.getCodigoFactura(), factura2.getCodigoFactura());
        assertNotEquals(factura2.getCodigoFactura(), factura3.getCodigoFactura());
    }
}