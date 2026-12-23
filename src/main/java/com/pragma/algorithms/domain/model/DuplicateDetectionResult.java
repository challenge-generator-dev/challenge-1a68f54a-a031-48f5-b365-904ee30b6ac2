package com.pragma.algorithms.domain.model;

import java.util.Optional;

/**
 * Resultado de una detección de duplicados con trabajo instrumentado.
 *
 * <p>La ausencia de duplicados se representa con {@link Optional#empty()} en
 * lugar de valores centinela ambiguos como cadenas vacías o índices negativos.
 * El conteo de operaciones permite comparar el costo real de la línea base
 * O(n²) contra la solución esperada O(n) basada en {@code HashSet}.</p>
 *
 * @param duplicateFound {@code true} si se encontró al menos un identificador repetido
 * @param firstDuplicate primer identificador duplicado hallado, si existe
 * @param operationCount operaciones instrumentadas durante la detección
 * @param inputSize cantidad de identificadores evaluados
 */
public record DuplicateDetectionResult(
        boolean duplicateFound,
        Optional<String> firstDuplicate,
        long operationCount,
        int inputSize) {

    public DuplicateDetectionResult {
        if (firstDuplicate == null) {
            throw new IllegalArgumentException("firstDuplicate no puede ser nulo; use Optional.empty()");
        }
        if (operationCount < 0) {
            throw new IllegalArgumentException("operationCount no puede ser negativo: " + operationCount);
        }
        if (inputSize < 0) {
            throw new IllegalArgumentException("inputSize no puede ser negativo: " + inputSize);
        }
        if (duplicateFound && firstDuplicate.isEmpty()) {
            throw new IllegalArgumentException("duplicateFound exige informar firstDuplicate");
        }
        if (!duplicateFound && firstDuplicate.isPresent()) {
            throw new IllegalArgumentException("firstDuplicate debe estar vacío cuando no hay duplicados");
        }
        if (firstDuplicate.isPresent() && firstDuplicate.get().isBlank()) {
            throw new IllegalArgumentException("firstDuplicate no puede ser un identificador vacío");
        }
    }

    /**
     * Fábrica para el caso sin duplicados, que evita que cada implementación
     * construya manualmente el {@link Optional} vacío.
     *
     * @param operationCount operaciones ejecutadas
     * @param inputSize elementos evaluados
     * @return resultado consistente sin duplicado
     */
    public static DuplicateDetectionResult noDuplicates(long operationCount, int inputSize) {
        return new DuplicateDetectionResult(false, Optional.empty(), operationCount, inputSize);
    }

    /**
     * Fábrica para el caso con duplicado localizado.
     *
     * @param transactionId identificador repetido
     * @param operationCount operaciones ejecutadas
     * @param inputSize elementos evaluados
     * @return resultado consistente con duplicado
     */
    public static DuplicateDetectionResult withDuplicate(
            String transactionId, long operationCount, int inputSize) {
        return new DuplicateDetectionResult(true, Optional.of(transactionId), operationCount, inputSize);
    }

    /**
     * Trabajo promedio por elemento, usado para contrastar el crecimiento
     * lineal esperado frente al cuadrático de la línea base.
     *
     * @return operaciones por elemento, o cero si la entrada está vacía
     */
    public double operationsPerElement() {
        return inputSize == 0 ? 0.0d : (double) operationCount / inputSize;
    }
}