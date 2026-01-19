package com.inventario.excepciones;

public class LoginException extends Exception {
    private static final long serialVersionUID = 1L;
    
    public LoginException(String mensaje) {
        super(mensaje);
    }
}