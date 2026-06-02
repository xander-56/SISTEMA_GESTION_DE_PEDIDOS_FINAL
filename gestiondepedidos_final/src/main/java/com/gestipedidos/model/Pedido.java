package com.gestipedidos.model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String idPedido;
    private Cliente cliente;
    private List<Producto> productos;
    
    public Pedido(String idPedido, Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser null");
        }
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.productos = new ArrayList<>();
    }
    
    public void agregarProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser null");
        }
        productos.add(producto);
    }
    
    public void eliminarProducto(Producto producto) {
        productos.remove(producto);
    }
    

    public double calcularTotal() {
        if (productos.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (Producto p : productos) {
            total += p.calcularPrecioFinal();
        }
        return total;
    }
    
    public boolean isEmpty() {
        return productos.isEmpty();
    }
    

    public String getIdPedido() { return idPedido; }
    public Cliente getCliente() { return cliente; }
    public List<Producto> getProductos() { return new ArrayList<>(productos); } // Defensive copy
    
    public void mostrarResumen() {
        System.out.println("=== RESUMEN DEL PEDIDO ===");
        System.out.println("Pedido ID: " + idPedido);
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Productos:");
        for (Producto p : productos) {
            System.out.println("  • " + p);
        }
        System.out.println("Total bruto: " + calcularTotal() + "€");
        System.out.println("==========================");
    }
}