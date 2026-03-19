package com.startup.repository;

import com.startup.model.Tarea;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TareaRepository {
    private final List<Tarea> tareas;
    private long nextId;

    public TareaRepository() {
        this.tareas = new ArrayList<>();
        this.nextId = 1;
    }

    public Tarea save(Tarea tarea) {
        if (tarea.getId() == 0) tarea.setId(nextId++);
        tareas.add(tarea);
        return tarea;
    }

    public List<Tarea> findAll() { return new ArrayList<>(tareas); }

    public Optional<Tarea> findById(long id) {
        return tareas.stream().filter(t -> t.getId() == id).findFirst();
    }

    public boolean deleteById(long id) { return tareas.removeIf(t -> t.getId() == id); }
    public int size() { return tareas.size(); }
    public void clear() { tareas.clear(); nextId = 1; }
}
