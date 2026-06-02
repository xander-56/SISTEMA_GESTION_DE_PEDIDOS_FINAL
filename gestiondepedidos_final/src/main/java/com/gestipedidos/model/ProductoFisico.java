package com.gestipedidos.model;


public class ProductoFisico extends Producto {
    private double peso; 
    private String zonaEnvio; 
    
    public ProductoFisico(String id, String nombre, double precioBase, double peso, String zonaEnvio) {
        super(id, nombre, precioBase);
        if (peso < 0) throw new IllegalArgumentException("Peso no puede ser negativo");
        this.peso = peso;
        this.zonaEnvio = zonaEnvio;
    }
    
    
    public double calcularCosteEnvio() {
        switch (zonaEnvio.toLowerCase()) {
            case "españa": return 0.0;
            case "francia": 
            case "italia": 
            case "portugal": return 5.0;
            default: return 10.0; // Resto del mundo
        }
    }
    
    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() + calcularCosteEnvio();
    }
    
    public double getPeso() { return peso; }
    public void setPeso(double peso) {
    if (peso < 0) {
        throw new IllegalArgumentException("El peso no puede ser negativo");
    }
    this.peso = peso;
}
    public String getZonaEnvio() { return zonaEnvio; }
    public void setZonaEnvio(String zonaEnvio) { this.zonaEnvio = zonaEnvio; }
    
    @Override
    public String toString() {
        return getNombre() + " (Físico) - " + calcularPrecioFinal() + "€ (Envío: " + calcularCosteEnvio() + "€)";
    }
}