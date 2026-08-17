package com.ejemplo.enums;

import org.junit.Test;
import static org.junit.Assert.*;

public class TareaTest {

    @Test
    public void testCrearTarea() {
        Tarea tarea = new Tarea("Informe UML", EstadoTarea.EN_PROCESO, Nivel.MEDIO);

        assertEquals("Informe UML", tarea.getNombre());
        assertEquals(EstadoTarea.EN_PROCESO, tarea.getEstado());
        assertEquals(Nivel.MEDIO, tarea.getNivel());
        assertEquals(2, tarea.getEstado().getCodigo());
        assertEquals(2, tarea.getNivel().getCodigo());
    }
}
