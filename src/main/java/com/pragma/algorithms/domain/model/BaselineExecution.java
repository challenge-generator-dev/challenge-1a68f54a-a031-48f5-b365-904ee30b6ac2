package com.pragma.algorithms.domain.model;

/**
 * Resultado controlado de una ejecución del algoritmo de referencia, cuyo
 * comportamiento cuadrático sirve como punto de comparación para las
 * implementaciones optimizadas.
 *
 * <p>Además del conteo de comparaciones instrumentadas conserva si se halló un
 * duplicado, de modo que las pruebas puedan verificar equivalencia funcional
 * entre la línea base y la solución del participante.</p>
 *
 * @param comparisonCount comparaciones par a par ejecutadas por la línea base
 * @param duplicateFound {@code true} si la línea base detectó al menos un duplicado
 */
public record BaselineExecution(long comparisonCount, boolean duplicateFound) {

    public BaselineExecution {
        if (comparisonCount < 0) {
            throw new IllegalArgumentException("comparisonCount no puede ser negativo: " + comparisonCount);
        }
    }

    /**
     * Trabajo esperado para una comparación par a par completa de {@code n}
     * elementos: {@code n * (n - 1) / 2}. Sirve para contrastar la medición
     * contra la cota teórica O(n²) de la línea base.
     *
     * @param inputSize tamaño de la muestra evaluada
     * @return número máximo de comparaciones entre pares distintos
     */
    public static long quadraticComparisonBound(int inputSize) {
        if (inputSize < 0) {
            throw new IllegalArgumentException("inputSize no puede ser negativo: " + inputSize);
        }
        return (long) inputSize * (inputSize - 1L) / 2L;
    }

    /**
     * Verifica si la ejecución respetó la cota cuadrática esperada, con un
     * margen para implementaciones que cortan temprano al hallar duplicados.
     *
     * @param inputSize tamaño de la muestra evaluada
     * @return {@code true} si el conteo no supera la cota teórica
     */
    public boolean respectsQuadraticBound(int inputSize) {
        return comparisonCount <= quadraticComparisonBound(inputSize);
    }

    /**
     * Compara el resultado funcional con el de una implementación optimizada
     * sin acoplar la línea base al tipo de salida del detector.
     *
     * @param optimizedDuplicateFound resultado de la implementación optimizada
     * @return {@code true} si ambos algoritmos coinciden en la presencia de duplicados
     */
    public boolean matchesOptimizedOutcome(boolean optimizedDuplicateFound) {
        return duplicateFound == optimizedDuplicateFound;
    }
}