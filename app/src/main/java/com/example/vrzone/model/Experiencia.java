package com.example.vrzone.model;

import java.io.Serializable;

public class Experiencia implements Serializable {
    private int idExperiencia;
    private String nombre;
    private String descripcion;
    private int duracionMinutos;
    private String genero;
    private int edadMinima;

    public int getIdExperiencia() { return idExperiencia; }
    public void setIdExperiencia(int idExperiencia) { this.idExperiencia = idExperiencia; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getDuracionMinutos() { return duracionMinutos; }
    public void setDuracionMinutos(int duracionMinutos) { this.duracionMinutos = duracionMinutos; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public int getEdadMinima() { return edadMinima; }
    public void setEdadMinima(int edadMinima) { this.edadMinima = edadMinima; }

    @Override
    public String toString() {
        return nombre;
    }
}
