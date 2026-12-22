# Guia de Trabajo Autonomo (TA) — Sesion 21: EDA

**Asignatura:** Estructuras de Datos y Algoritmos (`CDS-0202`)  
**Fecha:** Martes `22/12/2026` (`17:00 – 20:00` • 3 horas) | **Carga SGA:** `1.0h TA` (`Elaborar informe con el arbol de llamadas recursivas de MergeSort`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos

---

## Parte 1: Arbol de Llamadas Recursivas de MergeSort

Dibuja paso a paso el **arbol completo de llamadas recursivas** para el arreglo `[38, 27, 43, 3, 9, 82, 10]`:

1. **Fase de division (bajada):**
   - Muestra cada subarreglo `[izq..der]`, el calculo de `medio = izq + (der - izq) / 2` y sus dos hijos hasta llegar a subarreglos de tamaño `1` (caso base `izq >= der`).
2. **Fase de fusion (subida):**
   - Indica en cada nodo padre el resultado ordenado devuelto por `merge()` y el orden exacto en que se ejecutan las fusiones.
3. **Analisis de complejidad:**
   - Cuenta cuantos niveles tiene el arbol (`ceil(log2 n)`).
   - Explica por que el trabajo combinado por nivel es `O(n)` y por que el total garantizado en mejor, promedio y peor caso es `O(n log n)` con espacio auxiliar `O(n)`.

---

## Parte 2: Completar los 4 TODO en Java (`src/`)

Resuelve los 4 bloques `TODO` del proyecto base:
1. **`src/DivisorMitades.java` (`TODO 1`):** `calcularPuntoMedio`, `copiarIzquierda` y `copiarDerecha`.
2. **`src/MezcladorOrdenado.java` (`TODO 2`):** `merge()` usando arreglos auxiliares, punteros `i`, `j`, `k`, condicion `<=` y conteo de comparaciones.
3. **`src/MergeSortEnteros.java` (`TODO 3`):** `mergeSort()` recursivo con caso base `izq >= der`.
4. **`src/MergeSortEstableObjetos.java` (`TODO 4`):** ordenamiento estable de `Pedido[]` por `prioridad` ascendente.

Compila y verifica en consola:
```bash
javac -d out src/*.java
java -cp out Main
```

Salida esperada al completar los 4 `TODO`:
```text
Mitad [0..5]: medio=2 | izq=[20, 5, 14] | der=[8, 3, 19]
Fusion directa: [2, 4, 7, 10, 12, 15] | comp=5
MergeSort enteros: [3, 9, 10, 27, 38, 43, 82] | comp=14
Pedidos estables: [B1(P1), B2(P1), A1(P2), A2(P2), C1(P3)]
```

---

## Parte 3: Flujo Completo Obligatorio en GitHub (Sesion 3h) e Informe PDF
1. Crear un `Issue` en tu repositorio publico de GitHub por cada `TODO` (`TODO 1`..`TODO 4`).
2. Resolver cada `TODO` en su propia rama, realizar `commit` descriptivo y abrir un `Pull Request` hacia `main` antes de fusionar.
3. Subir el **informe PDF** (`Apellido_Nombre_Taller_S21_EDA.pdf`) en Moodle con caratula ESPAM MFL, el **arbol de llamadas recursivas**, analisis `O(n log n)`, capturas de consola y el enlace publico de GitHub antes del **Domingo 27/12/2026 — 23:59**.
