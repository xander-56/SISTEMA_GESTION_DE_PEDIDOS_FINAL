package com.gestipedidos;

import com.gestipedidos.model.*;
import com.gestipedidos.service.Tienda;

public class Main {
    
    private static final String PAIS_DEFECTO = "España";
    
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE PEDIDOS ===\n");
        
        Cliente cliente = new Cliente("C001", "Juan Pérez", "juan@email.com", 
                                      "Calle Principal 123", 
                                      PAIS_DEFECTO, 6, true);
        
        Pedido pedido = new Pedido("P001", cliente);
        
        ProductoFisico teclado = new ProductoFisico("PROD001", "Teclado Mecánico", 50.0, 1.2, 
                                                    PAIS_DEFECTO);
        ProductoDigital software = new ProductoDigital("PROD002", "Office Suite", 100.0, 2.5, 
                                                       "Premium", "GENERAL");
        ProductoFisico mouse = new ProductoFisico("PROD003", "Mouse Gaming", 25.0, 0.5, 
                                                  PAIS_DEFECTO);
        
        pedido.agregarProducto(teclado);
        pedido.agregarProducto(software);
        pedido.agregarProducto(mouse);
        
        pedido.mostrarResumen();
        
        Tienda tienda = new Tienda();
        Factura factura = tienda.realizarVenta(cliente, pedido);
        
        factura.imprimirFactura();
    }
}