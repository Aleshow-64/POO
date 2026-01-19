package com.inventario.servicio;

import com.inventario.excepciones.LoginException;
import com.inventario.modelo.Usuario;
import java.util.ArrayList;

public class ServicioAutenticacion {
    private ArrayList<Usuario> usuarios;
    
    public ServicioAutenticacion() {
        usuarios = new ArrayList<>();
        // Usuarios de prueba
        usuarios.add(new Usuario("admin", "admin123", "Administrador"));
        usuarios.add(new Usuario("usuario1", "pass123", "Juan Pérez"));
        usuarios.add(new Usuario("usuario2", "pass456", "María García"));
    }
    
    public Usuario autenticar(String nombreUsuario, String clave) throws LoginException {
        if (nombreUsuario == null || nombreUsuario.trim().isEmpty()) {
            throw new LoginException("El nombre de usuario no puede estar vacío");
        }
        
        if (clave == null || clave.trim().isEmpty()) {
            throw new LoginException("La clave no puede estar vacía");
        }
        
        for (Usuario usuario : usuarios) {
            if (usuario.getNombreUsuario().equals(nombreUsuario)) {
                if (usuario.getClave().equals(clave)) {
                    return usuario;
                } else {
                    throw new LoginException("Clave incorrecta");
                }
            }
        }
        
        throw new LoginException("Usuario no encontrado");
    }
    
    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }
}