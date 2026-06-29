package com.example.vrzone.model;

import java.io.Serializable;

public class Reserva implements Serializable {
    private int idReserva;
    private int idCliente;
    private int idEstacion;
    private int idExperiencia;
    private String fecha;
    private String horaInicio;
    private String horaFin;
    private String estado;
    private String jugadores;
    private Cliente cliente;
    private Estacion estacion;
    private Experiencia experiencia;

    public int getIdReserva() { return idReserva; }
    public void setIdReserva(int idReserva) { this.idReserva = idReserva; }
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public int getIdEstacion() { return idEstacion; }
    public void setIdEstacion(int idEstacion) { this.idEstacion = idEstacion; }
    public int getIdExperiencia() { return idExperiencia; }
    public void setIdExperiencia(int idExperiencia) { this.idExperiencia = idExperiencia; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public String getHoraInicio() { return horaInicio; }
    public void setHoraInicio(String horaInicio) { this.horaInicio = horaInicio; }
    public String getHoraFin() { return horaFin; }
    public void setHoraFin(String horaFin) { this.horaFin = horaFin; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getJugadores() { return jugadores; }
    public void setJugadores(String jugadores) { this.jugadores = jugadores; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Estacion getEstacion() { return estacion; }
    public void setEstacion(Estacion estacion) { this.estacion = estacion; }
    public Experiencia getExperiencia() { return experiencia; }
    public void setExperiencia(Experiencia experiencia) { this.experiencia = experiencia; }
}
