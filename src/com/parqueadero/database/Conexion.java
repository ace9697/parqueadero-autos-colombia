package com.parqueadero.database;
import java.sql.Connection;
import java.sql.DriverManager;
public class Conexion {public static Connection conectar() {
    try {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sistema_parqueo",
                "root",
                ""
        );
    } catch (Exception e) {
        System.out.println("Error de conexión");
        return null;
    }
}
}
