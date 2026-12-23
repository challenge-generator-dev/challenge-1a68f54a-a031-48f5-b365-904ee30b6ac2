package com.pragma.algorithms.domain.model;

import java.util.List;
import java.util.Objects;

/**
 * Muestra inmutable de identificadores de transacciones sobre la que se ejecuta
 * un algoritmo de detección de duplicados o de frecuencias.
 *
 * <p>El componente {@code values} se copia de forma defensiva en el constructor
 * compacto: ninguna mutación posterior de la lista original puede alterar la
 * muestra, lo que garantiza mediciones reproducibles entre la línea base y las
 * implementaciones optimizadas.</p>
 *
 * @param algorithmId identificador lógico del algoritmo evaluado; no puede ser nulo ni vacío
 * @param values identificadores de transacciones de la muestra; no puede ser nulo ni contener nulos
 */
public record AlgorithmSample(String algorithmId, List<String> values) {

    public AlgorithmSample {
        Objects.requireNonNull(algorithmId, "algorithmId no puede ser nulo");
        Objects.requireNonNull(values, "values no puede ser nulo");
        if (algorithmId.isBlank()) {
            throw new IllegalArgumentException("algorithmId no puede estar vacío");
        }
        if (values.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("values no puede contener identificadores nulos");
        }
        values = List.copyOf(values);
    }

    /**
     * Tamaño de entrada efectivo usado por los analizadores para estimar el
     * crecimiento del trabajo del algoritmo.
     *
     * @return cantidad de identificadores en la muestra
     */
    public int inputSize() {
        return values.size();
    }

    /**
     * Indica si la muestra no contiene elementos, caso borde que los
     * algoritmos deben resolver sin comparaciones ni accesos innecesarios.
     *
     * @return {@code true} cuando la muestra está vacía
     */
    public boolean isEmpty() {
        return values.isEmpty();
    }

    /**
     * Crea una submuestra con los primeros {@code size} elementos, útil para
     * construir las series de tamaños de entrada de los benchmarks.
     *
     * @param size cantidad de elementos a conservar
     * @return nueva muestra inmutable con el mismo identificador de algoritmo
     */
    public AlgorithmSample truncateTo(int size) {
        if (size < 0 || size > values.size()) {
            throw new IllegalArgumentException("size fuera del rango de la muestra: " + size);
        }
        return new AlgorithmSample(algorithmId, values.subList(0, size));
    }
}