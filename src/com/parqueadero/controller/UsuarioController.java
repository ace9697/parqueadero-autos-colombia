package com.parqueadero.controller;

import com.parqueadero.model.Usuario;
import com.parqueadero.service.UsuarioService;

public class UsuarioController {
    public void verUsuarios() {
        service.mostrarUsuarios();
    }
    UsuarioService service = new UsuarioService();

    public void registrarUsuario(String nombre, String telefono) {
        Usuario usuario = new Usuario(nombre, telefono);
        service.crearUsuario(usuario);
    }
}
