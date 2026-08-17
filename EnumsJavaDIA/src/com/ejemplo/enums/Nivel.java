package com.ejemplo.enums;

public enum Nivel {
    BAJO(1), MEDIO(2), ALTO(3);

    private final int codigo;

    Nivel(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }
}
