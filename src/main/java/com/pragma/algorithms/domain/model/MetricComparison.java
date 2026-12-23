package com.pragma.algorithms.domain.model;

import java.util.Objects;

/**
 * Resultado comparativo de una línea base y una implementación optimizada para
 * un mismo tamaño de entrada. Conserva speedup, reducción de trabajo, variación
 * de memoria y el outcome para que una regresión no desaparezca detrás de un
 * promedio agregado.
 *
 * @param inputSize cantidad de elementos de las muestras emparejadas
 * @param speedup factor de tiempo línea base / optimizado
 * @param operationReductionPercent porcentaje de reducción de operaciones
 * @param memoryDeltaBytes variación de memoria; un valor positivo implica mayor consumo
 * @param outcome clasificación textual de la comparación
 */
public record MetricComparison(
        int inputSize,
        double speedup,
        double operationReductionPercent,
        long memoryDeltaBytes,
        String outcome) {

    public MetricComparison {
        if (inputSize < 0) {
            throw new IllegalArgumentException("inputSize no puede ser negativo: " + inputSize);
        }
        if (Double.isNaN(speedup) || speedup < 0.0d) {
            throw new IllegalArgumentException("speedup debe ser un número no negativo: " + speedup);
        }
        if (Double.isNaN(operationReductionPercent)) {
            throw new IllegalArgumentException("operationReductionPercent no puede ser NaN");
        }
        if (Double.isFinite(operationReductionPercent) && operationReductionPercent > 100.0d) {
            throw new IllegalArgumentException(
                    "operationReductionPercent no puede superar 100: " + operationReductionPercent);
        }
        outcome = normalizeOutcome(outcome);
    }

    public MetricComparison(
            int inputSize,
            double speedup,
            double operationReductionPercent,
            long memoryDeltaBytes,
            Object outcome) {
        this(
                inputSize,
                speedup,
                operationReductionPercent,
                memoryDeltaBytes,
                normalizeOutcome(outcome));
    }

    /**
     * Verifica los tres criterios objetivos de la comparación contra los
     * umbrales configurados, sin sustituir el outcome informado por el evaluador.
     *
     * @param thresholds umbrales de aceptación
     * @return {@code true} si speedup, operaciones y memoria cumplen
     */
    public boolean meets(OptimizationThresholds thresholds) {
        Objects.requireNonNull(thresholds, "thresholds no puede ser nulo");
        return speedup >= thresholds.minSpeedup()
                && operationReductionPercent >= thresholds.minOperationReductionPercent()
                && memoryDeltaBytes <= thresholds.maxMemoryIncreaseBytes();
    }

    public boolean isRegression() {
        if (isInconclusive()) {
            return false;
        }
        return outcomeContains("REGRES", "EMPEOR", "WORS", "FAIL")
                || speedup < 1.0d
                || operationReductionPercent < 0.0d;
    }

    public boolean isImprovement() {
        if (isInconclusive() || isRegression()) {
            return false;
        }
        return outcomeContains("MEJOR", "IMPROV", "CUMPLE", "SUCCESS")
                || (speedup >= 1.0d && operationReductionPercent >= 0.0d);
    }

    public boolean isInconclusive() {
        return outcomeContains("INCONCLUS", "NO_CONCLUYENTE", "NO CONCLUYENTE", "INDETERMIN");
    }

    public long memoryIncreaseBytes() {
        return Math.max(0L, memoryDeltaBytes);
    }

    public long memoryReductionBytes() {
        return Math.max(0L, -memoryDeltaBytes);
    }

    public double operationReductionRatio() {
        return operationReductionPercent / 100.0d;
    }

    public String describe() {
        return "inputSize=" + inputSize
                + ", speedup=" + speedup
                + ", operationReductionPercent=" + operationReductionPercent
                + ", memoryDeltaBytes=" + memoryDeltaBytes
                + ", outcome=" + outcome;
    }

    private boolean outcomeContains(String... tokens) {
        for (String token : tokens) {
            if (containsIgnoreCase(outcome, token)) {
                return true;
            }
        }
        return false;
    }

    private static boolean containsIgnoreCase(String text, String token) {
        int lastStart = text.length() - token.length();
        for (int start = 0; start <= lastStart; start++) {
            if (text.regionMatches(true, start, token, 0, token.length())) {
                return true;
            }
        }
        return false;
    }

    private static String normalizeOutcome(Object value) {
        Objects.requireNonNull(value, "outcome no puede ser nulo");
        String normalized = value instanceof Enum<?> enumValue
                ? enumValue.name()
                : value.toString();
        normalized = normalized.trim();
        if (normalized.isBlank()) {
            throw new IllegalArgumentException("outcome no puede estar vacío");
        }
        return normalized;
    }
}