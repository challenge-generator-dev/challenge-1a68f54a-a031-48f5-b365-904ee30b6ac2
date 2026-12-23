package com.pragma.algorithms.domain.model;

import java.util.Objects;

/**
 * Umbrales objetivos para aceptar una optimización: speedup mínimo, reducción
 * porcentual mínima de operaciones y aumento máximo de memoria. La validación
 * impide valores NaN, infinitos o combinaciones que no puedan evaluarse.
 *
 * @param minSpeedup factor mínimo aceptable; debe ser finito y mayor que cero
 * @param minOperationReductionPercent reducción mínima en el intervalo [0, 100]
 * @param maxMemoryIncreaseBytes aumento máximo de memoria en bytes, no negativo
 */
public record OptimizationThresholds(
        double minSpeedup,
        double minOperationReductionPercent,
        long maxMemoryIncreaseBytes) {

    public static final double MIN_OPERATION_REDUCTION = 0.0d;
    public static final double MAX_OPERATION_REDUCTION = 100.0d;

    public OptimizationThresholds {
        if (!Double.isFinite(minSpeedup) || minSpeedup <= 0.0d) {
            throw new IllegalArgumentException(
                    "minSpeedup debe ser finito y mayor que cero: " + minSpeedup);
        }
        if (!Double.isFinite(minOperationReductionPercent)
                || minOperationReductionPercent < MIN_OPERATION_REDUCTION
                || minOperationReductionPercent > MAX_OPERATION_REDUCTION) {
            throw new IllegalArgumentException(
                    "minOperationReductionPercent debe estar entre 0 y 100: "
                            + minOperationReductionPercent);
        }
        if (maxMemoryIncreaseBytes < 0L) {
            throw new IllegalArgumentException(
                    "maxMemoryIncreaseBytes no puede ser negativo: " + maxMemoryIncreaseBytes);
        }
    }

    public OptimizationThresholds(
            double minSpeedup,
            double minOperationReductionPercent,
            double maxMemoryIncreaseBytes) {
        this(
                minSpeedup,
                minOperationReductionPercent,
                toMemoryBudget(maxMemoryIncreaseBytes));
    }

    public static OptimizationThresholds permissive() {
        return new OptimizationThresholds(1.0d, 0.0d, Long.MAX_VALUE);
    }

    public boolean isMetBy(MetricComparison comparison) {
        Objects.requireNonNull(comparison, "comparison no puede ser nulo");
        return comparison.meets(this);
    }

    public boolean acceptsSpeedup(double speedup) {
        return !Double.isNaN(speedup) && speedup >= minSpeedup;
    }

    public boolean acceptsOperationReduction(double operationReductionPercent) {
        return !Double.isNaN(operationReductionPercent)
                && operationReductionPercent >= minOperationReductionPercent;
    }

    public boolean acceptsMemoryDelta(long memoryDeltaBytes) {
        return memoryDeltaBytes <= maxMemoryIncreaseBytes;
    }

    public boolean isStrict() {
        return minSpeedup > 1.0d
                || minOperationReductionPercent > 0.0d
                || maxMemoryIncreaseBytes < Long.MAX_VALUE;
    }

    public String describe() {
        return "minSpeedup=" + minSpeedup
                + ", minOperationReductionPercent=" + minOperationReductionPercent
                + ", maxMemoryIncreaseBytes=" + maxMemoryIncreaseBytes;
    }

    private static long toMemoryBudget(double value) {
        if (!Double.isFinite(value) || value < 0.0d) {
            throw new IllegalArgumentException(
                    "maxMemoryIncreaseBytes debe ser finito y no negativo: " + value);
        }
        if (value >= (double) Long.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        return (long) value;
    }
}