package com.startup.service;

import com.startup.exception.TareaException;
import com.startup.model.Tarea;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TareaServiceTest {
    private TareaService service;

    @BeforeEach
    void setUp() { service = new TareaService(); }

    @Test
    void agregarTarea_deberiaCrearTareaConIdAuto_cuandoDescripcionValida() {
        Tarea result = service.agregarTarea("Comprar leche");
        assertEquals(1, result.getId());
        assertEquals("Comprar leche", result.getDescripcion());
        assertFalse(result.isCompletada());
    }

    @Test
    void agregarTarea_deberiaLanzarExcepcion_cuandoDescripcionVacia() {
        assertThrows(TareaException.class, () -> service.agregarTarea(""));
    }

    @Test
    void agregarTarea_deberiaLanzarExcepcion_cuandoDescripcionNull() {
        assertThrows(TareaException.class, () -> service.agregarTarea(null));
    }

    @Test
    void agregarTarea_deberiaRecortarEspacios_cuandoDescripcionConEspacios() {
        assertEquals("Test", service.agregarTarea("  Test  ").getDescripcion());
    }

    @Test
    void listarTareas_deberiaRetornarListaVacia_cuandoNoHayTareas() {
        assertTrue(service.listarTareas().isEmpty());
    }

    @Test
    void listarTareas_deberiaRetornarTareas_cuandoHayTareas() {
        service.agregarTarea("T1"); service.agregarTarea("T2");
        assertEquals(2, service.listarTareas().size());
    }

    @Test
    void eliminarTarea_deberiaEliminarTarea_cuandoIndiceValido() {
        service.agregarTarea("T1"); service.agregarTarea("T2");
        service.eliminarTarea(0);
        assertEquals(1, service.listarTareas().size());
    }

    @Test
    void eliminarTarea_deberiaLanzarExcepcion_cuandoIndiceNegativo() {
        assertThrows(IndexOutOfBoundsException.class, () -> service.eliminarTarea(-1));
    }

    @Test
    void eliminarTarea_deberiaLanzarExcepcion_cuandoIndiceMayorALista() {
        assertThrows(IndexOutOfBoundsException.class, () -> service.eliminarTarea(5));
    }

    @Test
    void eliminarTarea_deberiaDejarListaVacia_cuandoSeEliminaUnicaTarea() {
        service.agregarTarea("Unica");
        service.eliminarTarea(0);
        assertTrue(service.listarTareas().isEmpty());
    }
}
