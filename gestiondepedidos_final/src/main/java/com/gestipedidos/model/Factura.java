package com.gestipedidos.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * Documento de salida que garantiza que la transacción se ha completado correctamente.
 * <p>
 * La factura contiene un desglose detallado de todos los conceptos:
 * <ul>
 *   <li>Total Neto (base imponible)</li>
 *   <li>IVA total aplicado</li>
 *   <li>Gastos de envío</li>
 *   <li>Descuentos aplicados</li>
 *   <li>Total final a pagar</li>
 * </ul>
 * </p>
 * 
 * @author Tu Nombre
 * @version 2.0
 * @see Tienda
 * @see Pedido
 * @see Cliente
 */
public class Factura {
    private String codigoFactura;
    private LocalDateTime fechaEmision;
    private Cliente cliente;
    private double totalNeto;
    private double totalIva;
    private double totalEnvio;
    private double totalDescuento;
    private double totalFinal;
    
    /**
     * Constructor de la factura. Genera automáticamente el código y la fecha.
     * 
     * @param cliente Cliente al que pertenece la factura
     * @param totalNeto Total neto (base imponible)
     * @param totalIva Total de IVA aplicado
     * @param totalEnvio Total de gastos de envío
     * @param totalDescuento Cantidad descontada
     * @param totalFinal Total final a pagar
     */
    public Factura(Cliente cliente, double totalNeto, double totalIva, 
                   double totalEnvio, double totalDescuento, double totalFinal) {
        this.codigoFactura = "FAC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.fechaEmision = LocalDateTime.now();
        this.cliente = cliente;
        this.totalNeto = totalNeto;
        this.totalIva = totalIva;
        this.totalEnvio = totalEnvio;
        this.totalDescuento = totalDescuento;
        this.totalFinal = totalFinal;
    }
    
    /**
     * Imprime la factura formateada por consola con un diseño legible.
     */
    public void imprimirFactura() {
        System.out.println("\n=== FACTURA ===");
        System.out.println("Código: " + codigoFactura);
        System.out.println("Fecha: " + fechaEmision.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("-----------------------------------");
        System.out.printf("Total Neto: %.2f€\n", totalNeto);
        System.out.printf("IVA: %.2f€\n", totalIva);
        System.out.printf("Gastos Envío: %.2f€\n", totalEnvio);
        System.out.printf("Descuento: %.2f€\n", totalDescuento);
        System.out.println("-----------------------------------");
        System.out.printf("TOTAL FINAL: %.2f€\n", totalFinal);
        System.out.println("================\n");
    }
    
    /**
     * Obtiene el código único de la factura.
     * 
     * @return Código de la factura
     */
    public String getCodigoFactura() { 
        return codigoFactura; 
    }
    
    /**
     * Obtiene la fecha y hora de emisión de la factura.
     * 
     * @return Fecha y hora de emisión
     */
    public LocalDateTime getFechaEmision() { 
        return fechaEmision; 
    }
    
    /**
     * Obtiene el total final a pagar.
     * 
     * @return Total final
     */
    public double getTotalFinal() { 
        return totalFinal; 
    }
    
    @Override
    public String toString() {
        return "Factura{" + codigoFactura + ", total=" + totalFinal + "€}";
    }
}