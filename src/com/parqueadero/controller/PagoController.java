package com.parqueadero.controller;

import com.parqueadero.model.Pago;
import com.parqueadero.service.PagoService;

import java.util.Date;

public class PagoController {

    private PagoService servicio = new PagoService();

    public void registrarPago(int idUsuario, double valor) {
        Pago pago = new Pago(idUsuario, valor, new Date());
        servicio.registrarPago(pago);
    }

    public void verPagos() {
        servicio.consultarPagos();
    }
}