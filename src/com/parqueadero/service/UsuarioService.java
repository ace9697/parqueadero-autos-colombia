package com.parqueadero.service;
import com.parqueadero.model.Usuario;
import com.parqueadero.database.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
public class UsuarioService {
    public void crearUsuario(Usuario usuario) {
        try {
            Connection con = Conexion.conectar();

            String sql = "INSERT INTO usuario(nombre, telefono) VALUES (?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getTelefono());

            ps.executeUpdate();

            System.out.println("Usuario creado correctamente");

        } catch (Exception e) {
            System.out.println("Error al crear usuario");
            e.printStackTrace();
        }
    }
}
