package com.inventario.modelo;

public class Usuario {
    private String nombreUsuario;
    private String clave;
    private String nombre;
    
    public Usuario(String nombreUsuario, String clave, String nombre) {
        this.nombreUsuario = nombreUsuario;
        this.clave = clave;
        this.nombre = nombre;
    }
    
    public String getNombreUsuario() {
        return nombreUsuario;
    }
    
    public String getClave() {
        return clave;
    }
    
    public String getNombre() {
        return nombre;
    }
}