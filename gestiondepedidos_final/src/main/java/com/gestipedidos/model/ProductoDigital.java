package com.gestipedidos.model;


public class ProductoDigital extends Producto {
    private double tamanioDescarga; 
    private String tipoLicencia;
    private String tipoIVA; 
    
    public ProductoDigital(String id, String nombre, double precioBase, 
                           double tamanioDescarga, String tipoLicencia, String tipoIVA) {
        super(id, nombre, precioBase);
        if (tamanioDescarga < 0) throw new IllegalArgumentException("Tamaño no puede ser negativo");
        this.tamanioDescarga = tamanioDescarga;
        this.tipoLicencia = tipoLicencia;
        this.tipoIVA = tipoIVA;
    }
    
    private double getPorcentajeIVA() {
        switch (tipoIVA.toUpperCase()) {
            case "REDUCIDO": return 0.10;
            case "SUPER": return 0.04;
            case "GENERAL":
            default: return 0.21;
        }
    }
    
    @Override
    public double calcularPrecioFinal() {
        double iva = getPorcentajeIVA();
        return getPrecioBase() * (1 + iva);
    }
    
    public double getTamanioDescarga() { return tamanioDescarga; }
    public void setTamanioDescarga(double tamanioDescarga) {
    if (tamanioDescarga < 0) {
        throw new IllegalArgumentException("El tamaño de descarga no puede ser negativo");
    }
    this.tamanioDescarga = tamanioDescarga;
}
    public String getTipoLicencia() { return tipoLicencia; }
    public void setTipoLicencia(String tipoLicencia) { this.tipoLicencia = tipoLicencia; }
    
    public String getTipoIVA() { return tipoIVA; }
    public void setTipoIVA(String tipoIVA) { this.tipoIVA = tipoIVA; }
    
    @Override
    public String toString() {
        return getNombre() + " (Digital) - " + calcularPrecioFinal() + "€ (IVA " + (getPorcentajeIVA()*100) + "%)";
    }
}