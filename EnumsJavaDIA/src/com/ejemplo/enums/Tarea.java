package com.ejemplo.enums;

public class Tarea {
    private String nombre;
    private EstadoTarea estado;
    private Nivel nivel;

    public Tarea(String nombre, EstadoTarea estado, Nivel nivel) {
        this.nombre = nombre;
        this.estado = estado;
        this.nivel = nivel;
    }

    public String getNombre() {
        return nombre;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public Nivel getNivel() {
        return nivel;
    }
}
