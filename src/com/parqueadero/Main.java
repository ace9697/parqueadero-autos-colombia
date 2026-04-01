package com.parqueadero;
import java.util.Scanner;
import com.parqueadero.controller.UsuarioController;
import com.parqueadero.controller.PagoController;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UsuarioController usuarioController = new UsuarioController();
        PagoController pagoController = new PagoController();

        int opcion;

        do {
            System.out.println("\n===== SISTEMA PARQUEADERO =====");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Ver usuarios");
            System.out.println("3. Registrar pago");
            System.out.println("4. Ver pagos");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    sc.nextLine(); // limpiar buffer
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Teléfono: ");
                    String telefono = sc.nextLine();

                    usuarioController.registrarUsuario(nombre, telefono);
                    break;

                case 2:
                    usuarioController.verUsuarios();
                    break;

                case 3:
                    System.out.print("ID Usuario: ");
                    int id = sc.nextInt();

                    System.out.print("Valor: ");
                    double valor = sc.nextDouble();

                    pagoController.registrarPago(id, valor);
                    break;

                case 4:
                    pagoController.verPagos();
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }
}