package com.parqueadero;


import com.parqueadero.controller.UsuarioController;

public class Main {
    public static void main(String[] args) {

        UsuarioController controller = new UsuarioController();

        controller.registrarUsuario("Felipe", "123456789");
    }
}