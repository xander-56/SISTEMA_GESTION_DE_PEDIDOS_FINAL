package com.gestipedidos.service;

import com.gestipedidos.model.*;

/**
 * Clase orquestadora que coordina el proceso de venta entre cliente, pedido y factura.
 * <p>
 * La tienda es el componente central del sistema. Se encarga de:
 * <ul>
 *   <li>Validar que el pedido sea correcto (no vacío)</li>
 *   <li>Calcular el IVA total de los productos digitales</li>
 *   <li>Calcular los costes de envío de los productos físicos</li>
 *   <li>Aplicar descuentos por fidelidad del cliente</li>
 *   <li>Generar la factura correspondiente</li>
 * </ul>
 * </p>
 * 
 * @author Tu Nombre
 * @version 2.0
 * @see Factura
 * @see Pedido
 * @see Cliente
 */
public class Tienda {
    

    /**
     * Realiza una venta completa, generando una factura con todos los desgloses.
     * 
     * @param cliente Cliente que realiza la compra (no puede ser null)
     * @param pedido Pedido con los productos (no puede estar vacío)
     * @return Factura generada con el desglose completo
     * @throws IllegalArgumentException si el pedido es null o está vacío
     */
    public Factura realizarVenta(Cliente cliente, Pedido pedido) {
        if (pedido == null || pedido.isEmpty()) {
            throw new IllegalArgumentException("No se puede procesar un pedido vacío");
        }
        
        double totalBruto = pedido.calcularTotal();
        
        double porcentajeDescuento = cliente.getPorcentajeDescuento();
        double descuento = totalBruto * porcentajeDescuento;
        
        double totalIva = calcularIvaTotal(pedido);
        double totalEnvio = calcularEnvioTotal(pedido);
        double totalNeto = totalBruto - totalIva - totalEnvio;
        
        double totalConDescuento = totalNeto * (1 - porcentajeDescuento);
        
        double totalFinal = totalConDescuento + totalIva + totalEnvio;
        
        Factura factura = new Factura(cliente, totalNeto, totalIva, totalEnvio, descuento, totalFinal);
        
        return factura;
    }
    
    /**
     * Calcula el IVA total del pedido sumando el IVA de cada producto digital.
     * 
     * @param pedido Pedido a analizar
     * @return Suma total del IVA de todos los productos digitales
     */
    private double calcularIvaTotal(Pedido pedido) {
        double ivaTotal = 0;
        for (Producto p : pedido.getProductos()) {
            if (p instanceof ProductoDigital) {
                // El IVA ya está incluido en el precio final del producto digital
                // Para desglosar necesitaríamos más lógica, simplificamos
                ivaTotal += p.getPrecioBase() * 0.21; // Ejemplo
            }
        }
        return ivaTotal;
    }
    
    /**
     * Calcula el coste de envío total del pedido sumando el coste de cada producto físico.
     * 
     * @param pedido Pedido a analizar
     * @return Suma total de los costes de envío
     */
    private double calcularEnvioTotal(Pedido pedido) {
        double envioTotal = 0;
        for (Producto p : pedido.getProductos()) {
            if (p instanceof ProductoFisico) {
                envioTotal += ((ProductoFisico) p).calcularCosteEnvio();
            }
        }
        return envioTotal;
    }
}