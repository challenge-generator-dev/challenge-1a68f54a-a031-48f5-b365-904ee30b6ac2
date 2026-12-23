package com.pragma.algorithms.domain.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Informe de la fase de evaluación. Relaciona las comparaciones emparejadas por
 * tamaño con un outcome global, los límites del experimento y las
 * recomendaciones; las colecciones se copian para que el reporte sea inmutable
 * y seguro de persistir.
 *
 * @param reportId identificador único del informe
 * @param generatedAt instante de generación
 * @param outcome clasificación global de la evaluación
 * @param comparisons comparaciones por tamaño de entrada
 * @param limits restricciones de validez de la medición
 * @param recommendations acciones sugeridas a partir de los resultados
 */
public record EvaluationReport(
        String reportId,
        Instant generatedAt,
        String outcome,
        List<MetricComparison> comparisons,
        List<String> limits,
        List<String> recommendations) implements Report {

    public EvaluationReport {
        Report.validateIdentity(reportId, generatedAt);
        outcome = normalizeOutcome(outcome);
        Objects.requireNonNull(comparisons, "comparisons no puede ser nulo");
        Objects.requireNonNull(limits, "limits no puede ser nulo");
        Objects.requireNonNull(recommendations, "recommendations no puede ser nulo");
        if (comparisons.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("comparisons no puede contener elementos nulos");
        }
        validateTextList(limits, "limits");
        validateTextList(recommendations, "recommendations");
        comparisons = List.copyOf(comparisons);
        limits = List.copyOf(limits);
        recommendations = List.copyOf(recommendations);
    }

    public EvaluationReport(
            String reportId,
            Instant generatedAt,
            Object outcome,
            List<MetricComparison> comparisons,
            List<String> limits,
            List<String> recommendations) {
        this(
                reportId,
                generatedAt,
                normalizeOutcome(outcome),
                comparisons,
                limits,
                recommendations);
    }

    public Optional<MetricComparison> comparisonForInputSize(int inputSize) {
        return comparisons.stream()
                .filter(comparison -> comparison.inputSize() == inputSize)
                .findFirst();
    }

    public List<MetricComparison> regressions() {
        return comparisons.stream()
                .filter(MetricComparison::isRegression)
                .toList();
    }

    public List<MetricComparison> inconclusiveComparisons() {
        return comparisons.stream()
                .filter(MetricComparison::isInconclusive)
                .toList();
    }

    public boolean hasRegressions() {
        boolean explicitlyClean = containsIgnoreCase(outcome, "SIN_REGRES")
                || containsIgnoreCase(outcome, "NO_REGRESSION")
                || containsIgnoreCase(outcome, "WITHOUT_REGRESSION");
        if (!explicitlyClean && outcomeContains("REGRES", "EMPEOR", "WORS", "FAIL")) {
            return true;
        }
        return comparisons.stream().anyMatch(MetricComparison::isRegression);
    }

    public boolean hasInconclusiveResults() {
        return outcomeContains("INCONCLUS", "NO_CONCLUYENTE", "NO CONCLUYENTE", "INDETERMIN")
                || comparisons.stream().anyMatch(MetricComparison::isInconclusive);
    }

    public boolean allComparisonsMeet(OptimizationThresholds thresholds) {
        Objects.requireNonNull(thresholds, "thresholds no puede ser nulo");
        return !comparisons.isEmpty()
                && comparisons.stream().allMatch(comparison -> comparison.meets(thresholds));
    }

    public double averageSpeedup() {
        return comparisons.stream()
                .mapToDouble(MetricComparison::speedup)
                .average()
                .orElse(0.0d);
    }

    public double minimumSpeedup() {
        return comparisons.stream()
                .mapToDouble(MetricComparison::speedup)
                .min()
                .orElse(0.0d);
    }

    public long maximumMemoryIncreaseBytes() {
        return comparisons.stream()
                .mapToLong(MetricComparison::memoryIncreaseBytes)
                .max()
                .orElse(0L);
    }

    public int comparedInputSizes() {
        return comparisons.size();
    }

    public boolean hasRecommendations() {
        return !recommendations.isEmpty();
    }

    public EvaluationReport withLimit(String limit) {
        Objects.requireNonNull(limit, "limit no puede ser nulo");
        if (limit.isBlank()) {
            throw new IllegalArgumentException("limit no puede estar vacío");
        }
        List<String> updated = new ArrayList<>(limits);
        updated.add(limit);
        return new EvaluationReport(reportId, generatedAt, outcome, comparisons, updated, recommendations);
    }

    public EvaluationReport withRecommendation(String recommendation) {
        Objects.requireNonNull(recommendation, "recommendation no puede ser nulo");
        if (recommendation.isBlank()) {
            throw new IllegalArgumentException("recommendation no puede estar vacío");
        }
        List<String> updated = new ArrayList<>(recommendations);
        updated.add(recommendation);
        return new EvaluationReport(reportId, generatedAt, outcome, comparisons, limits, updated);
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

    private static void validateTextList(List<String> values, String fieldName) {
        if (values.stream().anyMatch(value -> value == null || value.isBlank())) {
            throw new IllegalArgumentException(
                    fieldName + " no puede contener textos nulos o vacíos");
        }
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