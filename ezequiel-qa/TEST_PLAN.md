# Test Plan - CLI To-Do List

## 1. Scope
### In Scope
- TareaService: lógica de negocio (agregar, listar, eliminar)
- TareaRepository: persistencia en memoria (ArrayList)

### Out of Scope
- Main.java: interfaz CLI
- Integración con filesystem o BD

## 2. Test Strategy
- **Framework**: JUnit 5
- **Patrón**: AAA (Arrange-Act-Assert)
- **Mocking**: No requerido (ArrayList en memoria)

## 3. Test Cases

| ID | Descripción | Entrada | Esperado | Prioridad |
|----|-------------|---------|----------|-----------|
| TC-001 | Agregar tarea exitosa | "Comprar leche" | id=1, desc="Comprar leche" | Alta |
| TC-002 | Agregar null | null | TareaException | Alta |
| TC-003 | Agregar vacío | "" | TareaException | Alta |
| TC-004 | Agregar espacios | "   " | TareaException | Media |
| TC-005 | Múltiples tareas | "T1", "T2" | IDs autoincrementales | Alta |
| TC-006 | Listar vacío | sin tareas | lista.size=0 | Alta |
| TC-007 | Listar con tareas | 3 tareas | lista.size=3 | Alta |
| TC-008 | Eliminar índice válido | índice 0 | tarea removida | Alta |
| TC-009 | Eliminar índice negativo | -1 | IndexOutOfBoundsException | Alta |
| TC-010 | Eliminar índice mayor | 100 | IndexOutOfBoundsException | Alta |
| TC-011 | Eliminar única tarea | 1 tarea | lista vacía | Alta |

## 4. Criteria de Aceptación
- Cobertura TareaService: 100%
- Cobertura TareaRepository: 100%
- Patrón AAA en todos los tests
- Tests independientes

## 5. Cobertura Esperada

| Componente | Objetivo |
|------------|----------|
| TareaService | 100% |
| TareaRepository | 100% |
| Tarea (modelo) | 100% |
| Main | N/A |

```bash
mvn test        # ejecutar tests
mvn compile     # compilar
```
