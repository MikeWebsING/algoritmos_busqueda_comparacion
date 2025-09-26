# 🔍 Comparación de Algoritmos de Búsqueda: Secuencial vs. Binaria

## Objetivo del Proyecto
El objetivo principal de este proyecto es comparar la eficiencia de dos algoritmos fundamentales de búsqueda: la **Búsqueda Secuencial** y la **Búsqueda Binaria**. Se busca ilustrar cómo la organización de los datos (ordenados o desordenados) impacta significativamente el rendimiento de la búsqueda.

## Descripción General
Este programa de consola genera un arreglo de números aleatorios y luego realiza búsquedas de un elemento específico utilizando dos enfoques diferentes:
- **Búsqueda Secuencial:** Recorre el arreglo elemento por elemento hasta encontrar el objetivo o llegar al final. Funciona en arreglos desordenados.
- **Búsqueda Binaria:** Requiere que el arreglo esté previamente ordenado. Divide repetidamente el intervalo de búsqueda a la mitad hasta encontrar el elemento o determinar que no está presente.

El proyecto mide y compara el tiempo de ejecución de ambos algoritmos, demostrando la superioridad de la búsqueda binaria en arreglos grandes y ordenados.

## Estructura de Datos Principal
- **Arreglo (Array):** Se utiliza un arreglo de enteros para almacenar los datos sobre los cuales se realizan las operaciones de búsqueda. Para la búsqueda binaria, el arreglo se ordena previamente utilizando el algoritmo de **Burbuja Simple**.

## Tecnologías Utilizadas
- **Lenguaje de Programación:** Java
- **Entorno de Desarrollo:** NetBeans

## Instrucciones Básicas para Ejecutar el Proyecto
1.  Abre el proyecto en NetBeans.
2.  Compila el proyecto.
3.  Ejecuta la clase `Main.java` (que contiene el método `main`).
4.  Observa la salida en la consola, que mostrará los tiempos de ejecución y la eficiencia relativa de cada algoritmo de búsqueda.