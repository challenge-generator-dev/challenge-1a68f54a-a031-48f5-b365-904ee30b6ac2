package com.pragma.algorithms.domain.model;

import java.util.Objects;

/**
 * Métricas inmutables capturadas en una ejecución controlada de un algoritmo
 * para un tamaño de entrada concreto.
 *
 * <p>Las comparaciones y el tiempo transcurrido representan trabajo y costo;
 * el delta de memoria puede ser negativo cuando la estructura auxiliar se
 * libera antes de la lectura final, por lo que solo se validan como no
 * negativos el tamaño de entrada, las comparaciones y el tiempo.</p>
 *
 * @param algorithmId identificador del algoritmo medido
 * @param inputSize cantidad de elementos procesados
 * @param comparisonCount comparaciones o accesos instrumentados
 * @param elapsedNanos tiempo de ejecución en nanosegundos según el reloj del sistema
 * @param memoryBytesDelta variación de memoria atribuida a la ejecución
 */
public record AlgorithmMetrics(
        String algorithmId,
        int inputSize,
        long comparisonCount,
        long elapsedNanos,
        long memoryBytesDelta) {

    public AlgorithmMetrics {
        Objects.requireNonNull(algorithmId, "algorithmId no puede ser nulo");
        if (algorithmId.isBlank()) {
            throw new IllegalArgumentException("algorithmId no puede estar vacío");
        }
        if (inputSize < 0) {
            throw new IllegalArgumentException("inputSize no puede ser negativo: " + inputSize);
        }
        if (comparisonCount < 0) {
            throw new IllegalArgumentException("comparisonCount no puede ser negativo: " + comparisonCount);
        }
        if (elapsedNanos < 0) {
            throw new IllegalArgumentException("elapsedNanos no puede ser negativo: " + elapsedNanos);
        }
    }

    /**
     * Trabajo por elemento procesado; permite comparar de forma determinista
     * la línea base con las implementaciones optimizadas sin depender del reloj.
     *
     * @return comparaciones promedio por elemento, o cero si la entrada está vacía
     */
    public double comparisonsPerElement() {
        return inputSize == 0 ? 0.0d : (double) comparisonCount / inputSize;
    }

    /**
     * Tiempo promedio por elemento en nanosegundos, usado únicamente como
     * señal complementaria en los informes.
     *
     * @return nanosegundos por elemento, o cero si la entrada está vacía
     */
    public double nanosPerElement() {
        return inputSize == 0 ? 0.0d : (double) elapsedNanos / inputSize;
    }

    /**
     * Calcula el factor de reducción de trabajo respecto de otra medición del
     * mismo tamaño de entrada.
     *
     * @param baseline medición de referencia
     * @return factor {@code baseline / actual}; 1.0 cuando no hay trabajo comparable
     */
    public double workReductionFactorAgainst(AlgorithmMetrics baseline) {
        Objects.requireNonNull(baseline, "baseline no puede ser nulo");
        if (baseline.inputSize() != inputSize) {
            throw new IllegalArgumentException("Las métricas deben compartir inputSize para compararse");
        }
        if (comparisonCount == 0L) {
            return baseline.comparisonCount() == 0L ? 1.0d : Double.POSITIVE_INFINITY;
        }
        return (double) baseline.comparisonCount() / comparisonCount;
    }
}