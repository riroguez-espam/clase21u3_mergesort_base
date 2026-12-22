# Proyecto Base Sesion 21 — MergeSort (Divide y Venceras) en Java (EDA)

**Asignatura:** Estructuras de Datos y Algoritmos (`CDS-0202`) • Unidad 3  
**Docente:** Ing. Luiggi Alexander Jalca Saltos

Completa los **4 bloques `TODO`** dentro de `src/` y elabora el informe con el arbol de llamadas recursivas indicado en `guia_ta_arbol_recursivo_mergesort_eda_clase21.md` (incluida en la raiz).

Cada `TODO` permite compilar y ejecutar el proyecto de manera independiente:
- `TODO 1` (`src/DivisorMitades.java`): punto medio seguro y copia de mitades.
- `TODO 2` (`src/MezcladorOrdenado.java`): funcion `merge()` con punteros `i`, `j`, `k` y conteo de comparaciones.
- `TODO 3` (`src/MergeSortEnteros.java`): funcion recursiva `mergeSort()`.
- `TODO 4` (`src/MergeSortEstableObjetos.java`): MergeSort estable sobre `Pedido[]` por `prioridad`.

## Flujo obligatorio de GitHub (Sesion de 3 horas)
1. Crear un `Issue` por cada `TODO`.
2. Crear una rama desde `main` para resolver el `TODO`.
3. Hacer `commit` y `push` de la rama.
4. Abrir y fusionar el `Pull Request` hacia `main`.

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
