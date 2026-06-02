package com.gestipedidos.model;

public class Cliente {
    private String id;
    private String nombre;
    private String email;
    private String direccion;
    private String pais;
    private int anosAntiguedad;
    private boolean esVip;
    
    public Cliente(String id, String nombre, String email, String direccion, 
                   String pais, int anosAntiguedad, boolean esVip) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
        this.pais = pais;
        this.anosAntiguedad = anosAntiguedad;
        this.esVip = esVip;
    }
    
    
    public double getPorcentajeDescuento() {
        double descuento = 0.0;
        if (esVip) descuento += 0.10;
        if (anosAntiguedad > 5) descuento += 0.05;
        return Math.min(descuento, 0.15); // Máximo 15%
    }
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    
    public int getAnosAntiguedad() { return anosAntiguedad; }
    public void setAnosAntiguedad(int anosAntiguedad) { this.anosAntiguedad = anosAntiguedad; }
    
    public boolean isEsVip() { return esVip; }
    public void setEsVip(boolean esVip) { this.esVip = esVip; }
    
    @Override
    public String toString() {
        return nombre + " (" + email + ") - Antigüedad: " + anosAntiguedad + " años" + (esVip ? " - VIP" : "");
    }
}