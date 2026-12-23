package com.pragma.algorithms.domain.model;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Informe de la fase de análisis: consolida las métricas de la línea base por
 * tamaño de entrada, la complejidad estimada y las áreas de mejora detectadas.
 *
 * <p>Las colecciones se copian de forma defensiva para que el informe sea
 * seguro de persistir y de compartir entre el analizador, el evaluador y el
 * adaptador de archivos sin riesgo de modificaciones accidentales.</p>
 *
 * @param reportId identificador único del informe
 * @param algorithmId algoritmo analizado
 * @param generatedAt instante de generación
 * @param metrics métricas ordenadas por tamaño de entrada
 * @param estimatedComplexity complejidad estimada, por ejemplo {@code O(n^2)}
 * @param improvementAreas oportunidades de mejora identificadas
 */
public record AnalysisReport(
        String reportId,
        String algorithmId,
        Instant generatedAt,
        List<AlgorithmMetrics> metrics,
        String estimatedComplexity,
        List<String> improvementAreas) implements Report {

    public AnalysisReport {
        Report.validateIdentity(reportId, generatedAt);
        Objects.requireNonNull(algorithmId, "algorithmId no puede ser nulo");
        Objects.requireNonNull(metrics, "metrics no puede ser nulo");
        Objects.requireNonNull(estimatedComplexity, "estimatedComplexity no puede ser nulo");
        Objects.requireNonNull(improvementAreas, "improvementAreas no puede ser nulo");
        if (algorithmId.isBlank()) {
            throw new IllegalArgumentException("algorithmId no puede estar vacío");
        }
        if (estimatedComplexity.isBlank()) {
            throw new IllegalArgumentException("estimatedComplexity no puede estar vacío");
        }
        if (metrics.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("metrics no puede contener elementos nulos");
        }
        if (improvementAreas.stream().anyMatch(area -> area == null || area.isBlank())) {
            throw new IllegalArgumentException("improvementAreas no puede contener textos nulos o vacíos");
        }
        metrics = List.copyOf(metrics);
        improvementAreas = List.copyOf(improvementAreas);
    }

    /**
     * Recupera la métrica asociada a un tamaño de entrada concreto.
     *
     * @param inputSize tamaño buscado
     * @return métrica encontrada, o vacío si ese tamaño no fue medido
     */
    public Optional<AlgorithmMetrics> metricForInputSize(int inputSize) {
        return metrics.stream()
                .filter(metric -> metric.inputSize() == inputSize)
                .findFirst();
    }

    /**
     * Suma el trabajo instrumentado de todas las ejecuciones del análisis.
     *
     * @return total de comparaciones registradas
     */
    public long totalComparisons() {
        return metrics.stream().mapToLong(AlgorithmMetrics::comparisonCount).sum();
    }

    /**
     * Obtiene el mayor tamaño de entrada medido, útil para verificar que el
     * benchmark cubrió el volumen objetivo del sistema financiero.
     *
     * @return tamaño máximo, o cero si no hay métricas
     */
    public int largestInputSize() {
        return metrics.stream().mapToInt(AlgorithmMetrics::inputSize).max().orElse(0);
    }

    /**
     * Indica si el informe contiene oportunidades de mejora accionables.
     *
     * @return {@code true} cuando hay al menos un área registrada
     */
    public boolean hasImprovementAreas() {
        return !improvementAreas.isEmpty();
    }

    /**
     * Devuelve una copia del informe con un área de mejora adicional,
     * preservando la inmutabilidad del record.
     *
     * @param area descripción de la mejora
     * @return nuevo informe con el área incorporada
     */
    public AnalysisReport withImprovementArea(String area) {
        Objects.requireNonNull(area, "area no puede ser nulo");
        if (area.isBlank()) {
            throw new IllegalArgumentException("area no puede estar vacío");
        }
        List<String> updated = new java.util.ArrayList<>(improvementAreas);
        updated.add(area);
        return new AnalysisReport(reportId, algorithmId, generatedAt, metrics, estimatedComplexity, updated);
    }
}