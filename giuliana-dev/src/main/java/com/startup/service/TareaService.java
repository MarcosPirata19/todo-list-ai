package com.startup.service;

import com.startup.exception.TareaException;
import com.startup.model.Tarea;
import com.startup.repository.TareaRepository;
import java.util.List;

public class TareaService {
    private final TareaRepository repository;

    public TareaService() { this.repository = new TareaRepository(); }
    public TareaService(TareaRepository repository) { this.repository = repository; }

    public Tarea agregarTarea(String descripcion) {
        if (descripcion == null || descripcion.isBlank()) {
            throw new TareaException("La descripción no puede estar vacía");
        }
        Tarea tarea = new Tarea(descripcion.trim());
        return repository.save(tarea);
    }

    public List<Tarea> listarTareas() { return repository.findAll(); }

    public void eliminarTarea(int indice) {
        List<Tarea> tareas = repository.findAll();
        if (indice < 0 || indice >= tareas.size()) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
        repository.deleteById(tareas.get(indice).getId());
    }

    public Tarea completarTarea(int indice) {
        List<Tarea> tareas = repository.findAll();
        if (indice < 0 || indice >= tareas.size()) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
        Tarea tarea = tareas.get(indice);
        tarea.setCompletada(true);
        return tarea;
    }
}
