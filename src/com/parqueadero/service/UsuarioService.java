package com.parqueadero.service;

import com.parqueadero.model.Usuario;
import com.parqueadero.database.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioService {

    public void crearUsuario(Usuario usuario) {
        try {
            Connection conn = Conexion.getConnection();

            String sql = "INSERT INTO usuario(nombre, telefono) VALUES (?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getTelefono());

            ps.executeUpdate();

            System.out.println("✅ Usuario creado correctamente");

        } catch (Exception e) {
            System.out.println("❌ Error al crear usuario");
            e.printStackTrace();
        }
    }

    public void mostrarUsuarios() {
        try {
            Connection conn = Conexion.getConnection();

            String sql = "SELECT * FROM usuario";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n===== LISTA DE USUARIOS =====");

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id_usuario") +
                                " | Nombre: " + rs.getString("nombre") +
                                " | Teléfono: " + rs.getString("telefono")
                );
            }

        } catch (Exception e) {
            System.out.println("❌ Error al consultar usuarios");
            e.printStackTrace();
        }
    }
}