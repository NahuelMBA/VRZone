package com.example.vrzone.model;

import java.io.Serializable;

public class Pago implements Serializable {
    private int idPago;
    private int idReserva;
    private String fechaPago;
    private double monto;
    private String medio;

    public int getIdPago() { return idPago; }
    public void setIdPago(int idPago) { this.idPago = idPago; }
    public int getIdReserva() { return idReserva; }
    public void setIdReserva(int idReserva) { this.idReserva = idReserva; }
    public String getFechaPago() { return fechaPago; }
    public void setFechaPago(String fechaPago) { this.fechaPago = fechaPago; }
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
    public String getMedio() { return medio; }
    public void setMedio(String medio) { this.medio = medio; }
}
