--------------------------------------------------------------------------------
Contenido para todo-list-spec.md (Versión 1.0)
# Especificación: CLI To-Do List (v1.0)

## 1. Contexto
Este es el primer módulo de nuestra Startup Agéntica. El objetivo es crear una aplicación de consola (CLI) básica en Java para gestionar tareas, que servirá de base para futuras mejoras (Persistencia en BD, API REST, etc.) [10, 11].

## 2. Requerimientos Funcionales (MVP)
- **Agregar Tarea:** El usuario debe poder ingresar una descripción de tarea.
- **Listar Tareas:** Mostrar todas las tareas con un índice numérico.
- **Eliminar Tarea:** Eliminar una tarea seleccionando su índice.
- **Estado:** Las tareas se guardarán en memoria (ArrayList) por ahora [12, 13].

## 3. Stack Tecnológico
- **Lenguaje:** Java 21 o superior.
- **Herramienta de Construcción:** Maven o Gradle (a elección del agente).
- **Testing:** JUnit 5 para pruebas unitarias [14-16].

## 4. Reglas de Diseño e Implementación
- **Clean Code:** Nombres descriptivos y funciones pequeñas que hagan una sola cosa [17, 18].
- **Patrón de Diseño:** Estructura modular (Separación de lógica de negocio y entrada/salida) [19, 20].
- **Manejo de Errores:** Validar que el índice a eliminar exista y capturar entradas inválidas [21, 22].

--------------------------------------------------------------------------------
