package com.gestipedidos.model;

public abstract class Producto {
    private String id;
    private String nombre;
    private double precioBase;
    
    public Producto(String id, String nombre, double precioBase) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.id = id;
        this.nombre = nombre;
        this.precioBase = precioBase;
    }
    
    public abstract double calcularPrecioFinal();
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public double getPrecioBase() { return precioBase; }
    public void setPrecioBase(double precioBase) {
        if (precioBase < 0) throw new IllegalArgumentException("Precio no negativo");
        this.precioBase = precioBase;
    }
    
    @Override
    public String toString() {
        return nombre + " - Base: " + precioBase + "€";
    }
}