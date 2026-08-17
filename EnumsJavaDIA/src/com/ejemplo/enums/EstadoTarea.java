package com.ejemplo.enums;

public enum EstadoTarea {
    PENDIENTE(1), EN_PROCESO(2), COMPLETA(3);

    private final int codigo;

    EstadoTarea(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }
}
