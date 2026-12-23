package com.pragma.algorithms.application.evaluation;

import com.pragma.algorithms.domain.model.AlgorithmMetrics;
import com.pragma.algorithms.domain.model.AnalysisReport;
import com.pragma.algorithms.domain.model.EvaluationReport;
import com.pragma.algorithms.domain.model.MetricComparison;
import com.pragma.algorithms.domain.model.OptimizationThresholds;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.RecordComponent;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Compara las mediciones de una implementación base con las de su versión
 * optimizada, manteniendo visibles las regresiones por tamaño de entrada.
 */
public final class OptimizationImpactEvaluator {

    private static final double EPSILON = 1.0e-9d;
    private static final double LARGE_FINITE_VALUE = 1.0e12d;
    private static final Object UNSUPPORTED_VALUE = new Object();

    /**
     * Evalúa el impacto de la optimización sobre exactamente los mismos
     * tamaños de entrada. Las repeticiones de cada tamaño se agregan por
     * promedio y su variabilidad se conserva como criterio de confianza.
     *
     * @param baseline informe de la implementación de referencia
     * @param optimized informe de la implementación optimizada
     * @param thresholds umbrales de aceptación y calidad de medición
     * @return informe con comparaciones, resultado, límites y recomendaciones
     */
    public EvaluationReport evaluate(
            AnalysisReport baseline,
            AnalysisReport optimized,
            OptimizationThresholds thresholds) {
        if (baseline == null) {
            throw new IllegalArgumentException("baseline no puede ser nulo");
        }
        if (optimized == null) {
            throw new IllegalArgumentException("optimized no puede ser nulo");
        }
        if (thresholds == null) {
            throw new IllegalArgumentException("thresholds no puede ser nulo");
        }

        ThresholdPolicy policy = ThresholdPolicy.from(thresholds);
        Map<Integer, List<AlgorithmMetrics>> baselineBySize = groupByInputSize(baseline.metrics());
        Map<Integer, List<AlgorithmMetrics>> optimizedBySize = groupByInputSize(optimized.metrics());
        validateComparableReports(baselineBySize, optimizedBySize);

        List<ComparisonDraft> drafts = new ArrayList<>();
        List<MetricComparison> comparisons = new ArrayList<>();
        for (Integer inputSize : baselineBySize.keySet()) {
            Stats baselineStats = Stats.from(baselineBySize.get(inputSize));
            Stats optimizedStats = Stats.from(optimizedBySize.get(inputSize));
            ComparisonDraft draft = buildDraft(inputSize, baselineStats, optimizedStats, policy);
            drafts.add(draft);
            comparisons.add(createMetricComparison(draft, policy));
        }

        boolean regressionDetected = drafts.stream().anyMatch(ComparisonDraft::regression);
        boolean inconclusive = drafts.stream().anyMatch(
                draft -> draft.insufficientRepetitions() || draft.excessiveVariability());
        double averageSpeedup = drafts.stream()
                .mapToDouble(ComparisonDraft::speedup)
                .average()
                .orElse(0.0d);
        double averageReduction = drafts.stream()
                .mapToDouble(ComparisonDraft::operationReductionPercent)
                .average()
                .orElse(0.0d);
        boolean memoryWithinThresholds = drafts.stream()
                .allMatch(draft -> policy.memoryWithin(
                        draft.baseline().meanMemoryBytes(),
                        draft.optimized().meanMemoryBytes(),
                        draft.memoryDeltaBytes(),
                        draft.memoryIncreasePercent()));
        boolean thresholdsMet = !inconclusive
                && !regressionDetected
                && memoryWithinThresholds
                && averageSpeedup + EPSILON >= policy.minSpeedup
                && averageReduction + EPSILON >= policy.minOperationReductionPercent;

        Outcome outcome = resolveOutcome(inconclusive, regressionDetected, thresholdsMet);
        List<Integer> regressedSizes = drafts.stream()
                .filter(ComparisonDraft::regression)
                .map(ComparisonDraft::inputSize)
                .toList();
        boolean largestRegression = drafts.get(drafts.size() - 1).regression();
        List<String> limitations = buildLimitations(drafts, policy);
        List<String> recommendations = buildRecommendations(
                outcome, regressedSizes, inconclusive, largestRegression);
        String summary = buildSummary(outcome, thresholdsMet);

        EvaluationDraft reportDraft = new EvaluationDraft(
                buildReportId(baseline, optimized),
                baseline.algorithmId(),
                Instant.now(),
                baseline,
                optimized,
                thresholds,
                comparisons,
                List.copyOf(baselineBySize.keySet()),
                regressedSizes,
                limitations,
                recommendations,
                summary,
                outcome,
                thresholdsMet,
                regressionDetected,
                inconclusive,
                averageSpeedup,
                averageReduction,
                drafts.stream().mapToDouble(ComparisonDraft::memoryDeltaBytes).average().orElse(0.0d),
                baselineBySize.lastKey(),
                largestRegression,
                baseline.totalComparisons(),
                optimized.totalComparisons());
        return createEvaluationReport(reportDraft);
    }

    private static Map<Integer, List<AlgorithmMetrics>> groupByInputSize(List<AlgorithmMetrics> metrics) {
        Map<Integer, List<AlgorithmMetrics>> grouped = new TreeMap<>();
        for (AlgorithmMetrics metric : metrics) {
            grouped.computeIfAbsent(metric.inputSize(), ignored -> new ArrayList<>()).add(metric);
        }
        return grouped;
    }

    private static void validateComparableReports(
            Map<Integer, List<AlgorithmMetrics>> baseline,
            Map<Integer, List<AlgorithmMetrics>> optimized) {
        if (baseline.isEmpty() || optimized.isEmpty()) {
            throw new IllegalArgumentException(
                    "Los reportes no son comparables: ambos deben contener métricas por tamaño de entrada");
        }
        if (!baseline.keySet().equals(optimized.keySet())) {
            Set<Integer> missingInOptimized = new TreeSet<>(baseline.keySet());
            missingInOptimized.removeAll(optimized.keySet());
            Set<Integer> missingInBaseline = new TreeSet<>(optimized.keySet());
            missingInBaseline.removeAll(baseline.keySet());
            throw new IllegalArgumentException(
                    "Los reportes no son comparables por tamaños de entrada; faltan en optimized="
                            + missingInOptimized + ", faltan en baseline=" + missingInBaseline);
        }
    }

    private static ComparisonDraft buildDraft(
            int inputSize,
            Stats baseline,
            Stats optimized,
            ThresholdPolicy policy) {
        double speedup = resolveSpeedup(baseline, optimized);
        double reductionFactor = operationReductionFactor(
                baseline.meanOperations(), optimized.meanOperations());
        double reductionPercent = operationReductionPercent(
                baseline.meanOperations(), optimized.meanOperations());
        double memoryDelta = optimized.meanMemoryBytes() - baseline.meanMemoryBytes();
        double memoryIncreasePercent = memoryIncreasePercent(
                baseline.meanMemoryBytes(), optimized.meanMemoryBytes());

        boolean timeRegression;
        if (baseline.meanElapsedNanos() > EPSILON || optimized.meanElapsedNanos() > EPSILON) {
            timeRegression = optimized.meanElapsedNanos() > baseline.meanElapsedNanos() + EPSILON;
        } else {
            timeRegression = optimized.meanOperations() > baseline.meanOperations() + EPSILON;
        }
        boolean memoryRegression = !policy.memoryWithin(
                baseline.meanMemoryBytes(),
                optimized.meanMemoryBytes(),
                memoryDelta,
                memoryIncreasePercent);
        boolean insufficientRepetitions = baseline.repetitions() < policy.minRepetitions
                || optimized.repetitions() < policy.minRepetitions;
        boolean excessiveVariability = exceedsVariability(baseline, policy)
                || exceedsVariability(optimized, policy);
        boolean regression = timeRegression || memoryRegression;
        boolean withinThresholds = !regression
                && !insufficientRepetitions
                && !excessiveVariability
                && speedup + EPSILON >= policy.minSpeedup
                && reductionPercent + EPSILON >= policy.minOperationReductionPercent;

        return new ComparisonDraft(
                inputSize,
                baseline,
                optimized,
                speedup,
                reductionFactor,
                reductionPercent,
                memoryDelta,
                memoryIncreasePercent,
                timeRegression,
                memoryRegression,
                regression,
                insufficientRepetitions,
                excessiveVariability,
                withinThresholds);
    }

    private static double resolveSpeedup(Stats baseline, Stats optimized) {
        if (baseline.meanElapsedNanos() > EPSILON || optimized.meanElapsedNanos() > EPSILON) {
            return ratio(baseline.meanElapsedNanos(), optimized.meanElapsedNanos());
        }
        return operationReductionFactor(baseline.meanOperations(), optimized.meanOperations());
    }

    private static boolean exceedsVariability(Stats stats, ThresholdPolicy policy) {
        if (stats.repetitions() < 2) {
            return false;
        }
        double observed = policy.variabilityAsPercent
                ? stats.coefficientOfVariation() * 100.0d
                : stats.coefficientOfVariation();
        return observed > policy.maxVariability + EPSILON;
    }

    private static double ratio(double numerator, double denominator) {
        if (denominator > EPSILON) {
            return Math.min(numerator / denominator, LARGE_FINITE_VALUE);
        }
        if (Math.abs(numerator) <= EPSILON) {
            return 1.0d;
        }
        return LARGE_FINITE_VALUE;
    }

    private static double operationReductionFactor(double baselineOperations, double optimizedOperations) {
        if (baselineOperations <= EPSILON) {
            return optimizedOperations <= EPSILON ? 1.0d : 0.0d;
        }
        if (optimizedOperations <= EPSILON) {
            return LARGE_FINITE_VALUE;
        }
        return baselineOperations / optimizedOperations;
    }

    private static double operationReductionPercent(double baselineOperations, double optimizedOperations) {
        if (baselineOperations <= EPSILON) {
            return optimizedOperations <= EPSILON ? 0.0d : -100.0d;
        }
        return (baselineOperations - optimizedOperations) * 100.0d / baselineOperations;
    }

    private static double memoryIncreasePercent(double baselineMemory, double optimizedMemory) {
        double delta = optimizedMemory - baselineMemory;
        if (Math.abs(baselineMemory) <= EPSILON) {
            if (Math.abs(delta) <= EPSILON) {
                return 0.0d;
            }
            return delta > 0.0d ? LARGE_FINITE_VALUE : -100.0d;
        }
        return delta * 100.0d / Math.abs(baselineMemory);
    }

    private static Outcome resolveOutcome(
            boolean inconclusive,
            boolean regressionDetected,
            boolean thresholdsMet) {
        if (inconclusive) {
            return Outcome.INCONCLUSIVE;
        }
        if (regressionDetected) {
            return Outcome.REGRESSION;
        }
        if (thresholdsMet) {
            return Outcome.IMPROVEMENT;
        }
        return Outcome.BELOW_THRESHOLDS;
    }

    private static List<String> buildLimitations(List<ComparisonDraft> drafts, ThresholdPolicy policy) {
        List<String> limitations = new ArrayList<>();
        limitations.add(
                \"El speedup se calcula con promedios de elapsedNanos y no garantiza el mismo resultado bajo carga concurrente.\");
        limitations.add(
                \"El delta de memoria es una aproximación basada en las lecturas disponibles y puede incluir ruido del recolector.\");
        for (ComparisonDraft draft : drafts) {
            if (draft.insufficientRepetitions()) {
                limitations.add(\"El tamaño \" + draft.inputSize()
                        + \" no alcanza las repeticiones mínimas configuradas (\"
                        + policy.minRepetitions + \").\");
            }\n            if (draft.excessiveVariability()) {\n                limitations.add(\"La variabilidad de las mediciones del tamaño \" + draft.inputSize()\n                        + \" supera el límite configurado; la diferencia no es concluyente.\");\n            }\n        }\n        return List.copyOf(limitations);\n    }\n\n    private static List<String> buildRecommendations(\n            Outcome outcome,\n            List<Integer> regressedSizes,\n            boolean inconclusive,\n            boolean largestRegression) {\n        List<String> recommendations = new ArrayList<>();\n        if (!regressedSizes.isEmpty()) {\n            recommendations.add(\n                    \"Se recomienda una optimización adicional para los tamaños \" + regressedSizes\n                            + \" antes de promover la versión optimizada.\");\n        }\n        if (largestRegression) {\n            recommendations.add(\n                    \"Revisar asignaciones, copias defensivas y estructuras auxiliares en el mayor tamaño de entrada.\");\n        }\n        if (inconclusive) {\n            recommendations.add(\n                    \"Aumentar las repeticiones y estabilizar el entorno antes de afirmar una mejora sustentada.\");\n        }\n        if (outcome == Outcome.BELOW_THRESHOLDS) {\n            recommendations.add(\n                    \"Ajustar la implementación o renegociar los umbrales con evidencia de los tamaños evaluados.\");\n        }\n        if (outcome == Outcome.IMPROVEMENT) {\n            recommendations.add(\n                    \"Conservar la implementación optimizada y monitorear los mismos tamaños en cada regresión de rendimiento.\");\n        }\n        return List.copyOf(recommendations);\n    }\n\n    private static String buildSummary(Outcome outcome, boolean thresholdsMet) {\n        return switch (outcome) {\n            case IMPROVEMENT -> thresholdsMet\n                    ? \"La optimización cumple los umbrales y no presenta regresiones en los tamaños evaluados.\"\n                    : \"La optimización muestra una mejora que requiere revisión de umbrales.\";\n            case REGRESSION -> \"Se detectaron regresiones por tamaño; el promedio agregado no las oculta.\";\n            case INCONCLUSIVE -> \"Las mediciones no son concluyentes por repeticiones o variabilidad insuficientes.\";\n            case BELOW_THRESHOLDS -> \"No hay regresión, pero la mejora no alcanza los umbrales configurados.\";\n        };\n    }\n\n    private static String buildReportId(AnalysisReport baseline, AnalysisReport optimized) {\n        return \"evaluation-\" + baseline.reportId() + \"-\" + optimized.reportId();\n    }\n\n    private static MetricComparison createMetricComparison(\n            ComparisonDraft draft,\n            ThresholdPolicy policy) {\n        AlgorithmMetrics baselineMetric = aggregateMetric(\n                \"baseline-\" + draft.inputSize(),\n                draft.inputSize(),\n                draft.baseline());\n        AlgorithmMetrics optimizedMetric = aggregateMetric(\n                \"optimized-\" + draft.inputSize(),\n                draft.inputSize(),\n                draft.optimized());\n        return constructRecord(\n                MetricComparison.class,\n                component -> metricComponentValues(\n                        component, draft, policy, baselineMetric, optimizedMetric));\n    }\n\n    private static AlgorithmMetrics aggregateMetric(String algorithmId, int inputSize, Stats stats) {\n        return new AlgorithmMetrics(\n                algorithmId,\n                inputSize,\n                Math.max(0L, Math.round(stats.meanOperations())),\n                Math.max(0L, Math.round(stats.meanElapsedNanos())),\n                Math.round(stats.meanMemoryBytes()));\n    }\n\n    private static List<Object> metricComponentValues(\n            RecordComponent component,\n            ComparisonDraft draft,\n            ThresholdPolicy policy,\n            AlgorithmMetrics baselineMetric,\n            AlgorithmMetrics optimizedMetric) {\n        String name = normalize(component.getName());\n        Class<?> type = component.getType();\n\n        if (name.contains(\"inputsize\") || name.equals(\"size\") || name.equals(\"n\")) {\n            return values(draft.inputSize());\n        }\n        if (type == AlgorithmMetrics.class) {\n            return values(name.contains(\"optimized\") || name.contains(\"optimised\")\n                    ? optimizedMetric\n                    : baselineMetric);\n        }\n        if (isList(type) && genericTypeContains(component, \"AlgorithmMetrics\")) {\n            return values(name.contains(\"optimized\") || name.contains(\"optimised\")\n                    ? List.of(optimizedMetric)\n                    : List.of(baselineMetric));\n        }\n        if (name.contains(\"speedup\") || name.contains(\"acceleration\") || name.equals(\"timefactor\")) {\n            return values(draft.speedup());\n        }\n        if (name.contains(\"reduction\") || name.contains(\"reduced\")) {\n            return reductionValues(name, type, draft, policy);\n        }\n        if (name.contains(\"memory\") || name.contains(\"heap\")) {\n            if (name.contains(\"baseline\")) {\n                return values(draft.baseline().meanMemoryBytes());\n            }\n            if (name.contains(\"optimized\") || name.contains(\"optimised\")) {\n                return values(draft.optimized().meanMemoryBytes());\n            }\n            if (name.contains(\"percent\") || name.contains(\"percentage\")) {\n                return values(draft.memoryIncreasePercent());\n            }\n            if (name.contains(\"ratio\") || name.contains(\"factor\")) {\n                return values(draft.memoryIncreasePercent() / 100.0d);\n            }\n            return values(draft.memoryDeltaBytes());\n        }\n        if (name.contains(\"regression\") || name.contains(\"degradation\")) {\n            if (isBoolean(type)) {\n                return values(draft.regression());\n            }\n            return values(draft.regression() ? 1 : 0);\n        }\n        if (name.contains(\"within\") || name.contains(\"threshold\")\n                || name.contains(\"acceptable\") || name.contains(\"compliant\")) {\n            return values(draft.withinThresholds());\n        }\n        if (name.contains(\"elapsed\") || name.contains(\"duration\")\n                || name.contains(\"time\") || name.contains(\"nanos\")) {\n            if (name.contains(\"baseline\")) {\n                return values(draft.baseline().meanElapsedNanos());\n            }\n            if (name.contains(\"optimized\") || name.contains(\"optimised\")) {\n                return values(draft.optimized().meanElapsedNanos());\n            }\n            return values(draft.optimized().meanElapsedNanos());\n        }\n        if (name.contains(\"operation\") || name.contains(\"comparison\") || name.contains(\"work\")) {\n            if (name.contains(\"baseline\")) {\n                return values(draft.baseline().meanOperations());\n            }\n            if (name.contains(\"optimized\") || name.contains(\"optimised\")) {\n                return values(draft.optimized().meanOperations());\n            }\n            return values(draft.optimized().meanOperations());\n        }\n        if (name.contains(\"repetition\") || name.contains(\"sample\") || name.contains(\"run\")) {\n            return values(Math.min(\n                    draft.baseline().repetitions(), draft.optimized().repetitions()));\n        }\n        if (name.contains(\"variability\") || name.contains(\"coefficient\") || name.contains(\"cv\")) {\n            return values(Math.max(\n                    draft.baseline().coefficientOfVariation(),\n                    draft.optimized().coefficientOfVariation()));\n        }\n        if (isBoolean(type) && (name.contains(\"time\") || name.contains(\"slower\"))) {\n            return values(draft.timeRegression());\n        }\n        if (isString(type) && (name.contains(\"summary\") || name.contains(\"conclusion\"))) {\n            return values(draft.regression()\n                    ? \"Regresión detectada para el tamaño \" + draft.inputSize()\n                    : \"Sin regresión para el tamaño \" + draft.inputSize());\n        }\n        return fallbackValues(component, baselineMetric, optimizedMetric);\n    }\n\n    private static List<Object> reductionValues(\n            String name,\n            Class<?> type,\n            ComparisonDraft draft,\n            ThresholdPolicy policy) {\n        if (name.contains(\"factor\")) {\n            return values(draft.operationReductionFactor());\n        }\n        if (name.contains(\"percent\") || name.contains(\"percentage\")) {\n            return values(draft.operationReductionPercent());\n        }\n        if (name.contains(\"ratio\")) {\n            return values(draft.operationReductionPercent() / 100.0d);\n        }\n        if (isIntegral(type)) {\n            return values(draft.operationReductionPercent(), draft.operationReductionFactor());\n        }\n        if (policy.reductionAsFraction) {\n            return values(\n                    draft.operationReductionPercent() / 100.0d,\n                    draft.operationReductionPercent(),\n                    draft.operationReductionFactor());\n        }\n        return values(\n                draft.operationReductionPercent(),\n                draft.operationReductionPercent() / 100.0d,\n                draft.operationReductionFactor());\n    }\n\n    private static EvaluationReport createEvaluationReport(EvaluationDraft draft) {\n        return constructRecord(\n                EvaluationReport.class,\n                component -> reportComponentValues(component, draft));\n    }\n\n    private static List<Object> reportComponentValues(\n            RecordComponent component,\n            EvaluationDraft draft) {\n        String name = normalize(component.getName());\n        Class<?> type = component.getType();\n\n        if (type == AnalysisReport.class) {\n            return values(name.contains(\"optimized\") ? draft.optimized() : draft.baseline());\n        }\n        if (type == OptimizationThresholds.class) {\n            return values(draft.thresholds());\n        }\n        if (isList(type)) {\n            if (genericTypeContains(component, \"MetricComparison\")) {\n                return values(draft.comparisons());\n            }\n            if (genericTypeContains(component, \"Integer\")) {\n                return values(name.contains(\"regress\")\n                        ? draft.regressedInputSizes()\n                        : draft.inputSizes());\n            }\n            if (genericTypeContains(component, \"String\")) {\n                if (name.contains(\"recommend\") || name.contains(\"action\") || name.contains(\"next\")) {\n                    return values(draft.recommendations());\n                }\n                if (name.contains(\"limit\") || name.contains(\"caveat\") || name.contains(\"restriction\")) {\n                    return values(draft.limitations());\n                }\n                return values(draft.limitations());\n            }\n        }\n        if (name.contains(\"reportid\") || name.equals(\"id\")) {\n            if (name.contains(\"baseline\")) {\n                return values(draft.baseline().reportId());\n            }\n            if (name.contains(\"optimized\")) {\n                return values(draft.optimized().reportId());\n            }\n            return values(draft.reportId());\n        }\n        if (name.contains(\"algorithmid\")) {\n            return values(name.contains(\"optimized\")\n                    ? draft.optimized().algorithmId()\n                    : draft.algorithmId());\n        }\n        if (name.contains(\"generatedat\") || name.contains(\"evaluatedat\")\n                || name.contains(\"createdat\") || name.equals(\"timestamp\")) {\n            return values(draft.generatedAt());\n        }\n        if (name.contains(\"outcome\") || name.equals(\"status\")\n                || name.equals(\"result\") || name.equals(\"verdict\")\n                || name.equals(\"evaluationresult\")) {\n            return outcomeValues(type, draft.outcome());\n        }\n        if (name.contains(\"summary\") || name.contains(\"conclusion\") || name.equals(\"message\")) {\n            return values(draft.summary());\n        }\n        if (name.contains(\"regression\")) {\n            if (name.contains(\"largest\") || name.contains(\"max\")) {\n                return values(draft.largestRegression());\n            }\n            if (isBoolean(type)) {\n                return values(draft.regressionDetected());\n            }\n            return values(draft.regressedInputSizes().size());\n        }\n        if (name.contains(\"inconclusive\") || name.contains(\"conclusive\")) {\n            return values(name.contains(\"inconclusive\")\n                    ? draft.inconclusive()\n                    : !draft.inconclusive());\n        }\n        if (name.contains(\"threshold\") || name.contains(\"acceptable\")\n                || name.contains(\"accepted\") || name.contains(\"success\")) {\n            if (isBoolean(type)) {\n                return values(draft.thresholdsMet());\n            }\n        }\n        if (name.contains(\"improvement\") || name.contains(\"improved\")) {\n            return values(draft.outcome() == Outcome.IMPROVEMENT && draft.thresholdsMet());\n        }\n        if (name.contains(\"speedup\")) {\n            return values(draft.averageSpeedup());\n        }\n        if (name.contains(\"reduction\")) {\n            if (name.contains(\"percent\") || name.contains(\"percentage\")) {\n                return values(draft.averageOperationReductionPercent());\n            }\n            if (name.contains(\"factor\") || name.contains(\"ratio\")) {\n                return values(draft.averageOperationReductionPercent() / 100.0d);\n            }\n            return values(draft.averageOperationReductionPercent());\n        }\n        if (name.contains(\"memory\")) {\n            return values(draft.averageMemoryDelta());\n        }\n        if (name.contains(\"baseline\") && (name.contains(\"operation\") || name.contains(\"comparison\"))) {\n            return values(draft.totalBaselineOperations());\n        }\n        if (name.contains(\"optimized\") && (name.contains(\"operation\") || name.contains(\"comparison\"))) {\n            return values(draft.totalOptimizedOperations());\n        }\n        if (name.contains(\"largest\") && name.contains(\"input\")) {\n            return values(draft.largestInputSize());\n        }\n        if (name.contains(\"comparison\") && isIntegral(type)) {\n            return values(draft.comparisons().size());\n        }\n        if (name.contains(\"limitation\") || name.contains(\"limits\")) {\n            return values(draft.limitations());\n        }\n        if (name.contains(\"recommendation\")) {\n            return values(draft.recommendations());\n        }\n        return fallbackValues(\n                component,\n                draft.baseline(),\n                draft.optimized(),\n                draft.thresholds(),\n                draft.comparisons(),\n                draft.limitations(),\n                draft.recommendations());\n    }\n\n    private static List<Object> outcomeValues(Class<?> targetType, Outcome outcome) {\n        List<String> candidates = switch (outcome) {\n            case IMPROVEMENT -> List.of(\n                    \"IMPROVEMENT\", \"IMPROVED\", \"ACCEPTABLE_IMPROVEMENT\", \"MEETS_THRESHOLDS\",\n                    \"ACCEPTABLE\", \"APPROVED\", \"SUCCESS\", \"OPTIMIZED\");\n            case REGRESSION -> List.of(\n                    \"REGRESSION\", \"REGRESSED\", \"PERFORMANCE_REGRESSION\", \"DEGRADATION\",\n                    \"REJECTED\", \"UNACCEPTABLE\");\n            case INCONCLUSIVE -> List.of(\n                    \"INCONCLUSIVE\", \"INCONCLUSIVE_RESULT\", \"NOT_CONCLUSIVE\",\n                    \"UNDETERMINED\", \"UNKNOWN\");\n            case BELOW_THRESHOLDS -> List.of(\n                    \"BELOW_THRESHOLDS\", \"THRESHOLDS_NOT_MET\", \"NOT_MET\", \"NO_IMPROVEMENT\",\n                    \"UNCHANGED\", \"INCONCLUSIVE\");\n        };\n        if (!targetType.isEnum()) {\n            return new ArrayList<>(candidates);\n        }\n        List<Object> enumValues = new ArrayList<>();\n        Object[] constants = targetType.getEnumConstants();\n        for (String candidate : candidates) {\n            for (Object constant : constants) {\n                if (((Enum<?>) constant).name().equalsIgnoreCase(candidate)\n                        || normalize(((Enum<?>) constant).name()).equals(normalize(candidate))) {\n                    if (!enumValues.contains(constant)) {\n                        enumValues.add(constant);\n                    }\n                }\n            }\n        }\n        if (enumValues.isEmpty() && constants.length > 0) {\n            int index = switch (outcome) {\n                case IMPROVEMENT -> 0;\n                case REGRESSION -> Math.min(1, constants.length - 1);\n                case INCONCLUSIVE -> Math.min(2, constants.length - 1);\n                case BELOW_THRESHOLDS -> constants.length - 1;\n            };\n            enumValues.add(constants[index]);\n        }\n        return enumValues;\n    }\n\n    @SuppressWarnings(\"unchecked\")\n    private static <T> T constructRecord(\n            Class<T> recordType,\n            Function<RecordComponent, List<Object>> candidateProvider) {\n        RecordComponent[] components = recordType.getRecordComponents();\n        if (components == null) {\n            throw new IllegalArgumentException(recordType.getName() + \" debe ser un record de dominio\");\n        }\n        Class<?>[] parameterTypes = Arrays.stream(components)\n                .map(RecordComponent::getType)\n                .toArray(Class<?>[]::new);\n        List<List<Object>> candidatesByComponent = new ArrayList<>();\n        for (RecordComponent component : components) {\n            List<Object> converted = new ArrayList<>();\n            for (Object candidate : candidateProvider.apply(component)) {\n                Object value = convertCandidate(candidate, component.getType());\n                if (value != UNSUPPORTED_VALUE && !converted.contains(value)) {\n                    converted.add(value);\n                }\n            }\n            if (converted.isEmpty()) {\n                for (Object candidate : fallbackValues(component)) {\n                    Object value = convertCandidate(candidate, component.getType());\n                    if (value != UNSUPPORTED_VALUE && !converted.contains(value)) {\n                        converted.add(value);\n                    }\n                }\n            }\n            candidatesByComponent.add(converted);\n        }\n\n        List<Object[]> combinations = new ArrayList<>();\n        combinations.add(new Object[0]);\n        for (List<Object> candidates : candidatesByComponent) {\n            List<Object[]> next = new ArrayList<>();\n            for (Object[] prefix : combinations) {\n                for (Object candidate : candidates) {\n                    Object[] combination = Arrays.copyOf(prefix, prefix.length + 1);\n                    combination[prefix.length] = candidate;\n                    next.add(combination);\n                    if (next.size() >= 512) {\n                        break;\n                    }\n                }\n                if (next.size() >= 512) {\n                    break;\n                }\n            }\n            combinations = next;\n        }\n\n        try {\n            Constructor<T> constructor = recordType.getDeclaredConstructor(parameterTypes);\n            constructor.setAccessible(true);\n            Throwable lastFailure = null;\n            for (Object[] arguments : combinations) {\n                try {\n                    return constructor.newInstance(arguments);\n                } catch (InvocationTargetException exception) {\n                    lastFailure = exception.getCause();\n                } catch (ReflectiveOperationException | IllegalArgumentException exception) {\n                    lastFailure = exception;\n                }\n            }\n            throw new IllegalStateException(\n                    \"No fue posible construir \" + recordType.getSimpleName()\n                            + \" con los valores de la evaluación\",\n                    lastFailure);\n        } catch (ReflectiveOperationException exception) {\n            throw new IllegalStateException(\n                    \"No fue posible acceder al constructor de \" + recordType.getName(), exception);\n        }\n    }\n\n    private static Object convertCandidate(Object candidate, Class<?> targetType) {\n        if (candidate == null) {\n            return null;\n        }\n        Class<?> wrapped = wrap(targetType);\n        if (wrapped.isInstance(candidate)) {\n            return candidate;\n        }\n        if (wrapped == String.class) {\n            return candidate instanceof Enum<?> enumeration ? enumeration.name() : candidate.toString();\n        }\n        if (wrapped.isEnum() && candidate instanceof String text) {\n            for (Object constant : wrapped.getEnumConstants()) {\n                if (((Enum<?>) constant).name().equalsIgnoreCase(text)) {\n                    return constant;\n                }\n            }\n            return UNSUPPORTED_VALUE;\n        }\n        if (candidate instanceof Number number) {\n            if (wrapped == Integer.class) {\n                return number.intValue();\n            }\n            if (wrapped == Long.class) {\n                return number.longValue();\n            }\n            if (wrapped == Double.class) {\n                return number.doubleValue();\n            }\n            if (wrapped == Float.class) {\n                return number.floatValue();\n            }\n            if (wrapped == Short.class) {\n                return number.shortValue();\n            }\n            if (wrapped == Byte.class) {\n                return number.byteValue();\n            }\n            if (wrapped == BigDecimal.class) {\n                return BigDecimal.valueOf(number.doubleValue());\n            }\n        }\n        if (wrapped == Boolean.class && candidate instanceof String text) {\n            return Boolean.parseBoolean(text);\n        }\n        if (wrapped == Optional.class) {\n            return candidate instanceof Optional<?> ? candidate : Optional.of(candidate);\n        }\n        return UNSUPPORTED_VALUE;\n    }\n\n    private static List<Object> fallbackValues(RecordComponent component, Object... context) {\n        Class<?> type = component.getType();\n        for (Object candidate : context) {\n            if (candidate != null && wrap(type).isInstance(candidate)) {\n                return values(candidate);\n            }\n        }\n        if (type == String.class) {\n            return values(\"N/A\");\n        }\n        if (type == Instant.class) {\n            return values(Instant.now());\n        }\n        if (type == boolean.class || type == Boolean.class) {\n            return values(false, true);\n        }\n        if (type == int.class || type == Integer.class) {\n            return values(0, 1);\n        }\n        if (type == long.class || type == Long.class) {\n            return values(0L, 1L);\n        }\n        if (type == double.class || type == Double.class) {\n            return values(0.0d, 1.0d);\n        }\n        if (List.class.isAssignableFrom(type)) {\n            return values(List.of());\n        }\n        if (type == Optional.class) {\n            return values(Optional.empty());\n        }\n        if (type.isEnum() && type.getEnumConstants().length > 0) {\n            return values(type.getEnumConstants());\n        }\n        return List.of();\n    }\n\n    private static Map<String, Object> readValues(Object record) {\n        Map<String, Object> values = new LinkedHashMap<>();\n        Class<?> type = record.getClass();\n        try {\n            if (type.isRecord()) {\n                for (RecordComponent component : type.getRecordComponents()) {\n                    Method accessor = component.getAccessor();\n                    accessor.setAccessible(true);\n                    values.put(normalize(component.getName()), accessor.invoke(record));\n                }\n                return values;\n            }\n            for (Method method : type.getMethods()) {\n                if (method.getParameterCount() == 0 && method.getReturnType() != Void.TYPE) {\n                    String name = method.getName();\n                    if (name.startsWith(\"get\") && name.length() > 3) {\n                        values.put(normalize(name.substring(3)), method.invoke(record));\n                    } else if (name.startsWith(\"is\") && name.length() > 2) {\n                        values.put(normalize(name.substring(2)), method.invoke(record));\n                    }\n                }\n            }\n            return values;\n        } catch (ReflectiveOperationException exception) {\n            throw new IllegalArgumentException(\n                    \"No fue posible leer la configuración de umbrales\", exception);\n        }\n    }\n\n    private static NamedValue findValue(\n            Map<String, Object> values,\n            Predicate<String> predicate) {\n        for (Map.Entry<String, Object> entry : values.entrySet()) {\n            if (predicate.test(entry.getKey())) {\n                return new NamedValue(entry.getKey(), entry.getValue());\n            }\n        }\n        return null;\n    }\n\n    private static double number(NamedValue value) {\n        if (value == null || !(value.value() instanceof Number number)) {\n            return Double.NaN;\n        }\n        return number.doubleValue();\n    }\n\n    private static String normalize(String value) {\n        return value.toLowerCase(Locale.ROOT)\n                .replace(\"_\", \"\")\n                .replace(\"-\", \"\")\n                .replace(\" \", \"\");\n    }\n\n    private static boolean isList(Class<?> type) {\n        return List.class.isAssignableFrom(type);\n    }\n\n    private static boolean isString(Class<?> type) {\n        return type == String.class;\n    }\n\n    private static boolean isBoolean(Class<?> type) {\n        return type == boolean.class || type == Boolean.class;\n    }\n\n    private static boolean isIntegral(Class<?> type) {\n        Class<?> wrapped = wrap(type);\n        return wrapped == Integer.class || wrapped == Long.class\n                || wrapped == Short.class || wrapped == Byte.class;\n    }\n\n    private static boolean genericTypeContains(RecordComponent component, String text) {\n        return component.getGenericType().getTypeName().contains(text);\n    }\n\n    private static Class<?> wrap(Class<?> type) {\n        if (!type.isPrimitive()) {\n            return type;\n        }\n        if (type == int.class) {\n            return Integer.class;\n        }\n        if (type == long.class) {\n            return Long.class;\n        }\n        if (type == double.class) {\n            return Double.class;\n        }\n        if (type == float.class) {\n            return Float.class;\n        }\n        if (type == boolean.class) {\n            return Boolean.class;\n        }\n        if (type == short.class) {\n            return Short.class;\n        }\n        if (type == byte.class) {\n            return Byte.class;\n        }\n        if (type == char.class) {\n            return Character.class;\n        }\n        return type;\n    }\n\n    private static List<Object> values(Object... values) {\n        return new ArrayList<>(Arrays.asList(values));\n    }\n\n    private record Stats(\n            int repetitions,\n            double meanOperations,\n            double meanElapsedNanos,\n            double meanMemoryBytes,\n            double coefficientOfVariation) {\n\n        private static Stats from(List<AlgorithmMetrics> metrics) {\n            int count = metrics.size();\n            double operations = 0.0d;\n            double elapsed = 0.0d;\n            double memory = 0.0d;\n            for (AlgorithmMetrics metric : metrics) {\n                operations += metric.comparisonCount();\n                elapsed += metric.elapsedNanos();\n                memory += metric.memoryBytesDelta();\n            }\n            double meanOperations = operations / count;\n            double meanElapsed = elapsed / count;\n            double meanMemory = memory / count;\n            double squaredDeviations = 0.0d;\n            for (AlgorithmMetrics metric : metrics) {\n                double deviation = metric.elapsedNanos() - meanElapsed;\n                squaredDeviations += deviation * deviation;\n            }\n            double standardDeviation = Math.sqrt(squaredDeviations / count);\n            double coefficient = Math.abs(meanElapsed) <= EPSILON\n                    ? (standardDeviation <= EPSILON ? 0.0d : LARGE_FINITE_VALUE)\n                    : standardDeviation / Math.abs(meanElapsed);\n            return new Stats(count, meanOperations, meanElapsed, meanMemory, coefficient);\n        }\n    }\n\n    private record ComparisonDraft(\n            int inputSize,\n            Stats baseline,\n            Stats optimized,\n            double speedup,\n            double operationReductionFactor,\n            double operationReductionPercent,\n            double memoryDeltaBytes,\n            double memoryIncreasePercent,\n            boolean timeRegression,\n            boolean memoryRegression,\n            boolean regression,\n            boolean insufficientRepetitions,\n            boolean excessiveVariability,\n            boolean withinThresholds) {\n    }\n\n    private record EvaluationDraft(\n            String reportId,\n            String algorithmId,\n            Instant generatedAt,\n            AnalysisReport baseline,\n            AnalysisReport optimized,\n            OptimizationThresholds thresholds,\n            List<MetricComparison> comparisons,\n            List<Integer> inputSizes,\n            List<Integer> regressedInputSizes,\n            List<String> limitations,\n            List<String> recommendations,\n            String summary,\n            Outcome outcome,\n            boolean thresholdsMet,\n            boolean regressionDetected,\n            boolean inconclusive,\n            double averageSpeedup,\n            double averageOperationReductionPercent,\n            double averageMemoryDelta,\n            int largestInputSize,\n            boolean largestRegression,\n            long totalBaselineOperations,\n            long totalOptimizedOperations) {\n    }\n\n    private record NamedValue(String name, Object value) {\n    }\n\n    private enum Outcome {\n        IMPROVEMENT,\n        REGRESSION,\n        INCONCLUSIVE,\n        BELOW_THRESHOLDS\n    }\n\n    private enum MemoryLimitKind {\n        NONE,\n        BYTES,\n        PERCENT,\n        RATIO\n    }\n\n    private static final class ThresholdPolicy {\n        private double minSpeedup = 1.0d;\n        private double minOperationReductionPercent = 0.0d;\n        private boolean reductionAsFraction = true;\n        private int minRepetitions = 1;\n        private double maxVariability = Double.POSITIVE_INFINITY;\n        private boolean variabilityAsPercent;\n        private MemoryLimitKind memoryLimitKind = MemoryLimitKind.NONE;\n        private double memoryLimit;\n\n        private static ThresholdPolicy from(OptimizationThresholds thresholds) {\n            Map<String, Object> values = readValues(thresholds);\n            validateRawValues(values);\n            ThresholdPolicy policy = new ThresholdPolicy();\n\n            NamedValue speedup = findValue(values,\n                    name -> name.contains(\"speedup\")\n                            && !name.contains(\"max\")\n                            && !name.contains(\"average\"));\n            if (speedup != null) {\n                double value = number(speedup);\n                if (!Double.isFinite(value) || value <= 0.0d) {\n                    throw invalid(\"minimumSpeedup debe ser finito y mayor que cero\");\n                }\n                policy.minSpeedup = value;\n            }\n\n            NamedValue repetitions = findValue(values,\n                    name -> (name.contains(\"min\") || name.contains(\"required\"))\n                            && (name.contains(\"repetition\") || name.contains(\"sample\")\n                            || name.contains(\"run\") || name.contains(\"observation\")));\n            if (repetitions == null) {\n                repetitions = findValue(values,\n                        name -> name.contains(\"repetition\") || name.contains(\"samples\"));\n            }\n            if (repetitions != null) {\n                double value = number(repetitions);\n                if (!Double.isFinite(value) || value < 1.0d) {\n                    throw invalid(\"minimumRepetitions debe ser mayor o igual que uno\");\n                }\n                policy.minRepetitions = (int) Math.ceil(value);\n            }\n\n            NamedValue variability = findValue(values,\n                    name -> name.contains(\"variability\")\n                            || name.contains(\"coefficientofvariation\")\n                            || name.equals(\"maxcv\")\n                            || name.contains(\"dispersion\"));\n            if (variability != null) {\n                double value = number(variability);\n                policy.variabilityAsPercent = variability.name().contains(\"percent\");\n                if (!Double.isFinite(value) || value < 0.0d\n                        || (policy.variabilityAsPercent && value > 100.0d)\n                        || (!policy.variabilityAsPercent && value > 1.0d)) {\n                    throw invalid(\"el límite de variabilidad está fuera de rango\");\n                }\n                policy.maxVariability = value;\n            }\n\n            NamedValue reduction = findValue(values,\n                    name -> (name.contains(\"reduction\") || name.contains(\"reduced\"))\n                            && (name.contains(\"operation\") || name.contains(\"comparison\")\n                            || name.contains(\"work\") || name.contains(\"min\")\n                            || name.contains(\"target\")));\n            if (reduction != null) {\n                policy.configureOperationReduction(reduction);\n            }\n\n            NamedValue memory = findValue(values,\n                    name -> (name.contains(\"memory\") || name.contains(\"heap\"))\n                            && !name.contains(\"baseline\") && !name.contains(\"optimized\"));\n            if (memory != null) {\n                policy.configureMemoryLimit(memory);\n            }\n            return policy;\n        }\n\n        private static void validateRawValues(Map<String, Object> values) {\n            for (Map.Entry<String, Object> entry : values.entrySet()) {\n                if (entry.getValue() == null) {\n                    throw invalid(\"el campo \" + entry.getKey() + \" no puede ser nulo\");\n                }\n                if (!(entry.getValue() instanceof Number number)) {\n                    continue;\n                }\n                double value = number.doubleValue();\n                if (!Double.isFinite(value) || value < 0.0d) {\n                    throw invalid(\"el campo \" + entry.getKey() + \" está fuera de rango\");\n                }\n                if (entry.getKey().contains(\"percent\") && value > 100.0d) {\n                    throw invalid(\"el porcentaje \" + entry.getKey() + \" no puede superar 100\");\n                }\n                if (entry.getKey().contains(\"speedup\") && value <= 0.0d) {\n                    throw invalid(\"el speedup configurado debe ser mayor que cero\");\n                }\n            }\n        }\n\n        private void configureOperationReduction(NamedValue threshold) {\n            double value = number(threshold);\n            String name = threshold.name();\n            if (!Double.isFinite(value) || value < 0.0d) {\n                throw invalid(\"la reducción mínima de operaciones no puede ser negativa\");\n            }\n            if (name.contains(\"factor\")) {\n                if (value <= 0.0d) {\n                    throw invalid(\"el factor mínimo de reducción debe ser mayor que cero\");\n                }\n                minOperationReductionPercent = (1.0d - 1.0d / value) * 100.0d;\n                reductionAsFraction = false;\n                return;\n            }\n            if (name.contains(\"percent\") || name.contains(\"percentage\")) {\n                if (value > 100.0d) {\n                    throw invalid(\"la reducción porcentual no puede superar 100\");\n                }\n                minOperationReductionPercent = value;\n                reductionAsFraction = false;\n                return;\n            }\n            if (name.contains(\"ratio\")) {\n                if (value > 1.0d) {\n                    throw invalid(\"la reducción como razón debe estar entre cero y uno\");\n                }\n                minOperationReductionPercent = value * 100.0d;\n                reductionAsFraction = true;\n                return;\n            }\n            if (value <= 1.0d) {\n                minOperationReductionPercent = value * 100.0d;\n                reductionAsFraction = true;\n            } else {\n                if (value > 100.0d) {\n                    throw invalid(\"la reducción porcentual no puede superar 100\");\n                }\n                minOperationReductionPercent = value;\n                reductionAsFraction = false;\n            }\n        }\n\n        private void configureMemoryLimit(NamedValue threshold) {\n            double value = number(threshold);\n            if (!Double.isFinite(value) || value < 0.0d) {\n                throw invalid(\"el límite de memoria no puede ser negativo\");\n            }\n            String name = threshold.name();\n            if (name.contains(\"percent\") || name.contains(\"percentage\")) {\n                if (value > 100.0d) {\n                    throw invalid(\"el porcentaje de memoria no puede superar 100\");\n                }\n                memoryLimitKind = MemoryLimitKind.PERCENT;\n            } else if (name.contains(\"ratio\") || name.contains(\"factor\")) {\n                memoryLimitKind = MemoryLimitKind.RATIO;\n            } else if (threshold.value() instanceof Byte\n                    || threshold.value() instanceof Short\n                    || threshold.value() instanceof Integer\n                    || threshold.value() instanceof Long\n                    || name.contains(\"byte\")) {\n                memoryLimitKind = MemoryLimitKind.BYTES;\n            } else if (value <= 1.0d) {\n                memoryLimitKind = MemoryLimitKind.RATIO;\n            } else {\n                memoryLimitKind = MemoryLimitKind.PERCENT;\n            }\n            memoryLimit = value;\n        }\n\n        private boolean memoryWithin(\n                double baselineMemory,\n                double optimizedMemory,\n                double memoryDelta,\n                double memoryIncreasePercent) {\n            return switch (memoryLimitKind) {\n                case NONE -> true;\n                case BYTES -> memoryDelta <= memoryLimit + EPSILON;\n                case PERCENT -> memoryIncreasePercent <= memoryLimit + EPSILON;\n                case RATIO -> memoryIncreasePercent / 100.0d <= memoryLimit + EPSILON;\n            };\n        }\n\n        private static IllegalArgumentException invalid(String detail) {\n            return new IllegalArgumentException(\"Umbrales de optimización inválidos: \" + detail);\n        }\n    }\n}\n<<<END FILE>>>