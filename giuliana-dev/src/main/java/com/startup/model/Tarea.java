package com.startup.model;

public class Tarea {
    private long id;
    private String descripcion;
    private boolean completada;

    public Tarea() {
    }

    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.completada = false;
    }

    public Tarea(long id, String descripcion, boolean completada) {
        this.id = id;
        this.descripcion = descripcion;
        this.completada = completada;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tarea tarea = (Tarea) o;
        return id == tarea.id;
    }

    @Override
    public int hashCode() { return Long.hashCode(id); }

    @Override
    public String toString() {
        String estado = completada ? "[X]" : "[ ]";
        return estado + " " + id + ". " + descripcion;
    }
}
