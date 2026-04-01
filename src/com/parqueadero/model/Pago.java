package com.parqueadero.model;
import java.util.Date;
public class Pago {private int id;
    private int idUsuario;
    private double valor;
    private Date fecha;

    public Pago(int idUsuario, double valor, Date fecha) {
        this.idUsuario = idUsuario;
        this.valor = valor;
        this.fecha = fecha;
}
    public int getIdUsuario() { return idUsuario; }
    public double getValor() { return valor; }
    public Date getFecha() { return fecha; }
}
