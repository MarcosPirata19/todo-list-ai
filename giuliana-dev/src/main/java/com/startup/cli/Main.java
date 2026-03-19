package com.startup.cli;

import com.startup.model.Tarea;
import com.startup.service.TareaService;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final TareaService service = new TareaService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            switch (scanner.nextLine().trim()) {
                case "1" -> agregarTarea();
                case "2" -> listarTareas();
                case "3" -> eliminarTarea();
                case "4" -> { System.out.println("¡Hasta luego!"); salir = true; }
                default -> System.out.println("Opción inválida");
            }
        }
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== To-Do List CLI ===");
        System.out.println("1. Agregar  2. Listar  3. Eliminar  4. Salir");
        System.out.print("Opción: ");
    }

    private static void agregarTarea() {
        System.out.print("Descripción: ");
        try {
            service.agregarTarea(scanner.nextLine().trim());
            System.out.println("✓ Agregada");
        } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
    }

    private static void listarTareas() {
        List<Tarea> lista = service.listarTareas();
        if (lista.isEmpty()) { System.out.println("Sin tareas"); return; }
        for (int i = 0; i < lista.size(); i++) System.out.println((i+1) + ". " + lista.get(i));
    }

    private static void eliminarTarea() {
        listarTareas();
        if (service.listarTareas().isEmpty()) return;
        System.out.print("Índice: ");
        try {
            service.eliminarTarea(Integer.parseInt(scanner.nextLine().trim()) - 1);
            System.out.println("✓ Eliminada");
        } catch (NumberFormatException e) { System.out.println("Ingrese número"); }
        catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
    }
}
