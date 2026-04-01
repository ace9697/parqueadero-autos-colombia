package com.parqueadero.service;

import com.parqueadero.database.Conexion;
import com.parqueadero.model.Pago;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PagoService {

    public void registrarPago(Pago pago) {
        String sql = "INSERT INTO pago (id_usuario, valor, fecha) VALUES (?, ?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, pago.getIdUsuario());
            stmt.setDouble(2, pago.getValor());
            stmt.setTimestamp(3, new java.sql.Timestamp(pago.getFecha().getTime()));

            stmt.executeUpdate();
            System.out.println("✅ Pago registrado correctamente");

        } catch (Exception e) {
            System.out.println("❌ Error al registrar pago");
            e.printStackTrace();
        }
    }

    public void consultarPagos() {
        String sql = "SELECT p.id_pago, u.nombre AS nombre_usuario, p.valor, p.fecha " +
                "FROM pago p " +
                "JOIN usuario u ON p.id_usuario = u.id_usuario";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("📋 LISTA DE PAGOS:");

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id_pago") +
                                " | Usuario: " + rs.getString("nombre_usuario") +
                                " | Valor: $" + rs.getDouble("valor") +
                                " | Fecha: " + rs.getTimestamp("fecha")
                );
            }
        } catch (Exception e) {
            System.out.println("❌ Error al consultar pagos");
            e.printStackTrace();
        }
    }
}