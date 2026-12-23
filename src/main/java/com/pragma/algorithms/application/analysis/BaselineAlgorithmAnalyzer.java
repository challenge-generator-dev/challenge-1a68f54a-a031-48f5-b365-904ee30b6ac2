package com.pragma.algorithms.application.analysis;

import com.pragma.algorithms.domain.model.AlgorithmMetrics;
import com.pragma.algorithms.domain.model.AlgorithmSample;
import com.pragma.algorithms.domain.model.AnalysisReport;
import com.pragma.algorithms.domain.model.BaselineExecution;
import com.pragma.algorithms.domain.port.BaselineAlgorithm;
import com.pragma.algorithms.domain.port.ExecutionClock;
import com.pragma.algorithms.domain.port.MemoryMeter;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

/**
 * Analiza el costo computacional de la línea base ejecutándola sobre una serie
 * homogénea de muestras y consolidando métricas comparables por tamaño.
 *
 * <p>La clase pertenece a la capa de aplicación: orquesta los puertos del
 * dominio sin conocer sus implementaciones de infraestructura. La estimación
 * de crecimiento se apoya en los conteos deterministas de comparaciones, no en
 * los tiempos de reloj, de modo que las pruebas puedan reproducirla con dobles
 * de costo conocido.</p>
 */
public final class BaselineAlgorithmAnalyzer {

    private static final List<String> BASELINE_METHOD_NAMES = List.of(
            "execute", "run", "apply", "analyze", "evaluate", "measure", "detect",
            "executebaseline", "runbaseline", "baseline", "process");

    private static final List<String> CLOCK_METHOD_NAMES = List.of(
            "nanotime", "nownanos", "currentnanos", "currenttimenanos", "readnanos",
            "currenttimemillis", "currenttime", "nano", "read", "sample", "value",
            "getaslong", "now", "get", "measure");

    private static final List<String> MEMORY_METHOD_NAMES = List.of(
            "usedmemorybytes", "currentusedmemorybytes", "usedbytes", "currentusedbytes",
            "usedmemory", "currentusedmemory", "currentusage", "used", "usage",
            "readbytes", "read", "sample", "value", "getusedbytes", "getusedmemorybytes",
            "getaslong", "get", "measure");

    private final LongReading clockReading;
    private final LongReading memoryReading;

    public BaselineAlgorithmAnalyzer(ExecutionClock executionClock, MemoryMeter memoryMeter) {
        this.clockReading = buildClockReading(executionClock);
        this.memoryReading = buildMemoryReading(memoryMeter);
    }

    public BaselineAlgorithmAnalyzer() {
        this(null, null);
    }

    /**
     * Ejecuta la línea base para cada muestra válida y construye el informe de
     * análisis con métricas por tamaño, complejidad estimada y áreas de mejora.
     *
     * @param samples muestras homogéneas que cubren tamaños comparables
     * @param baseline algoritmo de referencia que se desea medir
     * @return informe completo; nunca un resultado parcial
     * @throws IllegalArgumentException si las muestras no admiten una comparación válida
     */
    public AnalysisReport analyze(List<AlgorithmSample> samples, BaselineAlgorithm baseline) {
        List<AlgorithmSample> orderedSamples = validateSamples(samples);
        if (baseline == null) {
            throw new IllegalArgumentException("La línea base no puede ser nula");
        }

        String algorithmId = orderedSamples.get(0).algorithmId();
        List<AlgorithmMetrics> metrics = new ArrayList<>(orderedSamples.size());
        for (AlgorithmSample sample : orderedSamples) {
            metrics.add(measureSample(sample, baseline, algorithmId));
        }

        String estimatedComplexity = estimateComplexity(metrics);
        return new AnalysisReport(
                "analysis-" + algorithmId + "-" + UUID.randomUUID(),
                algorithmId,
                Instant.now(),
                List.copyOf(metrics),
                estimatedComplexity,
                improvementAreas());
    }

    private static List<AlgorithmSample> validateSamples(List<AlgorithmSample> samples) {
        if (samples == null || samples.isEmpty()) {
            throw new IllegalArgumentException(
                    "Muestras inválidas: se requiere una serie no vacía de tamaños comparables");
        }

        Set<String> algorithmIds = new LinkedHashSet<>();
        Set<Integer> positiveSizes = new LinkedHashSet<>();
        for (int index = 0; index < samples.size(); index++) {
            AlgorithmSample sample = samples.get(index);
            if (sample == null) {
                throw new IllegalArgumentException(
                        "Muestra inválida en posición " + index + ": la referencia es nula");
            }
            int inputSize = sample.inputSize();
            if (inputSize < 0) {
                throw new IllegalArgumentException(
                        "Muestra inválida en posición " + index
                                + ": el tamaño de entrada no puede ser negativo (" + inputSize + ")");
            }
            String sampleAlgorithmId = sample.algorithmId();
            if (sampleAlgorithmId == null || sampleAlgorithmId.isBlank()) {
                throw new IllegalArgumentException(
                        "Muestra inválida en posición " + index
                                + ": algorithmId no puede ser nulo ni vacío");
            }
            algorithmIds.add(sampleAlgorithmId);
            if (inputSize > 0) {
                positiveSizes.add(inputSize);
            }
        }

        if (algorithmIds.size() > 1) {
            throw new IllegalArgumentException(
                    "Muestras no homogéneas: se mezclan los algoritmos " + algorithmIds);
        }
        if (positiveSizes.size() < 2) {
            throw new IllegalArgumentException(
                    "Tamaños de entrada no comparables: se requieren al menos dos tamaños "
                            + "positivos distintos y se recibieron " + positiveSizes);
        }

        List<AlgorithmSample> ordered = new ArrayList<>(samples);
        ordered.sort(Comparator.comparingInt(AlgorithmSample::inputSize));
        return ordered;
    }

    private AlgorithmMetrics measureSample(
            AlgorithmSample sample, BaselineAlgorithm baseline, String algorithmId) {
        long memoryBefore = memoryReading.read();
        long startedAt = clockReading.read();
        BaselineExecution execution = executeBaseline(baseline, sample);
        long elapsedNanos = Math.max(0L, clockReading.read() - startedAt);
        long memoryDelta = memoryReading.read() - memoryBefore;

        return new AlgorithmMetrics(
                algorithmId,
                sample.inputSize(),
                execution.comparisonCount(),
                elapsedNanos,
                memoryDelta);
    }

    private static String estimateComplexity(List<AlgorithmMetrics> metrics) {
        List<AlgorithmMetrics> usable = new ArrayList<>();
        for (AlgorithmMetrics metric : metrics) {
            if (metric.inputSize() > 0) {
                usable.add(metric);
            }
        }
        usable.sort(Comparator.comparingInt(AlgorithmMetrics::inputSize));

        List<Double> exponents = new ArrayList<>();
        for (int index = 1; index < usable.size(); index++) {
            AlgorithmMetrics previous = usable.get(index - 1);
            AlgorithmMetrics current = usable.get(index);
            if (current.inputSize() <= previous.inputSize()) {
                continue;
            }
            if (previous.comparisonCount() <= 0L || current.comparisonCount() <= 0L) {
                continue;
            }
            double sizeRatio = (double) current.inputSize() / previous.inputSize();
            double workRatio = (double) current.comparisonCount() / previous.comparisonCount();
            if (sizeRatio <= 1.0d || workRatio <= 0.0d) {
                continue;
            }
            double exponent = Math.log(workRatio) / Math.log(sizeRatio);
            if (!Double.isNaN(exponent) && !Double.isInfinite(exponent)) {
                exponents.add(exponent);
            }
        }

        if (exponents.isEmpty()) {
            return "indeterminada";
        }

        exponents.sort(Double::compareTo);
        double exponent = median(exponents);
        if (exponent < 0.5d) {
            return "O(1)";
        }
        if (exponent <= 1.35d) {
            return "O(n)";
        }
        if (exponent <= 1.75d) {
            return "O(n log n)";
        }
        if (exponent <= 2.4d) {
            return "O(n^2)";
        }
        if (exponent <= 3.4d) {
            return "O(n^3)";
        }
        return "O(n^" + Math.max(4L, Math.round(exponent)) + ")";
    }

    private static double median(List<Double> sortedValues) {
        int middle = sortedValues.size() / 2;
        if (sortedValues.size() % 2 == 1) {
            return sortedValues.get(middle);
        }
        return (sortedValues.get(middle - 1) + sortedValues.get(middle)) / 2.0d;
    }

    private static List<String> improvementAreas() {
        return List.of(
                "Pertenencia: para las consultas de pertenencia, reemplazar el recorrido "
                        + "lineal por un HashSet; contains pasa de O(n) a O(1) amortizado.",
                "Duplicados: para la detección de duplicados, sustituir la comparación par a "
                        + "par por una pasada con HashSet que ubique el primer repetido en O(n).",
                "Frecuencias: para el cálculo de frecuencias, acumular identificadores y "
                        + "conteos en un HashMap en una sola pasada O(n), evitando recuentos anidados.");
    }

    /*
     * Los puertos se invocan a través de un puente reflexivo pequeño y
     * contenido: la capa de aplicación no conoce la firma concreta publicada
     * por cada adaptador y las pruebas pueden inyectar dobles con costos
     * controlados sin acoplar el analizador a una implementación puntual.
     */
    private static BaselineExecution executeBaseline(
            BaselineAlgorithm baseline, AlgorithmSample sample) {
        Method method = findBaselineMethod(baseline, sample);
        if (method == null) {
            throw new IllegalStateException(
                    "El puerto BaselineAlgorithm no expone una operación de ejecución compatible");
        }
        Object result = invoke(baseline, method, baselineArguments(method, sample));
        return toBaselineExecution(result);
    }

    private static Method findBaselineMethod(BaselineAlgorithm baseline, AlgorithmSample sample) {
        Method selected = null;
        int bestScore = 0;
        for (Method method : baseline.getClass().getMethods()) {
            if (!isInstanceOperation(method) || method.getReturnType() == void.class) {
                continue;
            }
            if (method.getParameterCount() > 1) {
                continue;
            }

            int score = 0;
            int nameIndex = BASELINE_METHOD_NAMES.indexOf(
                    method.getName().toLowerCase(Locale.ROOT));
            if (nameIndex >= 0) {
                score += 10 - Math.min(nameIndex, 9);
            }

            Class<?> returnType = wrap(method.getReturnType());
            if (BaselineExecution.class.isAssignableFrom(returnType)) {
                score += 6;
            } else if (Number.class.isAssignableFrom(returnType)) {
                score += 3;
            } else if (returnType == Boolean.class) {
                score += 1;
            } else {
                score -= 2;
            }

            if (method.getParameterCount() == 0) {
                score -= 2;
            } else {
                Class<?> parameterType = method.getParameterTypes()[0];
                List<String> values = sample.values();
                if (parameterType.isInstance(sample)) {
                    score += 4;
                } else if (values != null && parameterType.isInstance(values)) {
                    score += 3;
                } else if (parameterType == Integer.class || parameterType == Long.class) {
                    score += 2;
                } else if (parameterType.isInstance(sample.algorithmId())) {
                    score += 1;
                } else {
                    score -= 6;
                }
            }

            if (method.getDeclaringClass().isInterface()) {
                score += 1;
            }
            if (score > bestScore) {
                bestScore = score;
                selected = method;
            }
        }
        return selected;
    }

    private static Object[] baselineArguments(Method method, AlgorithmSample sample) {
        if (method.getParameterCount() == 0) {
            return new Object[0];
        }
        Class<?> parameterType = method.getParameterTypes()[0];
        if (parameterType.isInstance(sample)) {
            return new Object[]{sample};
        }
        List<String> values = sample.values();
        if (values != null && parameterType.isInstance(values)) {
            return new Object[]{values};
        }
        if (parameterType == Integer.class) {
            return new Object[]{sample.inputSize()};
        }
        if (parameterType == Long.class) {
            return new Object[]{(long) sample.inputSize()};
        }
        String algorithmId = sample.algorithmId();
        if (algorithmId != null && parameterType.isInstance(algorithmId)) {
            return new Object[]{algorithmId};
        }
        throw new IllegalStateException(
                "No se pudo adaptar la muestra al parámetro " + parameterType.getName()
                        + " de la línea base");
    }

    private static BaselineExecution toBaselineExecution(Object result) {
        if (result == null) {
            return new BaselineExecution(0L, false);
        }
        if (result instanceof BaselineExecution execution) {
            return execution;
        }
        if (result instanceof Number number) {
            return new BaselineExecution(Math.max(0L, number.longValue()), false);
        }
        if (result instanceof Boolean duplicateFound) {
            return new BaselineExecution(duplicateFound ? 1L : 0L, duplicateFound);
        }
        long comparisons = readLongAccessor(result,
                List.of("comparisonCount", "operationCount", "comparisons", "comparisonCountTotal"));
        boolean duplicateFound = readBooleanAccessor(result,
                List.of("duplicateFound", "isDuplicateFound", "hasDuplicate"));
        return new BaselineExecution(Math.max(0L, comparisons), duplicateFound);
    }

    private static long readLongAccessor(Object target, List<String> accessorNames) {
        for (String accessorName : accessorNames) {
            Method method = findAccessor(target.getClass(), accessorName, false);
            if (method != null) {
                Object value = invoke(target, method, new Object[0]);
                if (value instanceof Number number) {
                    return number.longValue();
                }
            }
        }
        return 0L;
    }

    private static boolean readBooleanAccessor(Object target, List<String> accessorNames) {
        for (String accessorName : accessorNames) {
            Method method = findAccessor(target.getClass(), accessorName, true);
            if (method != null) {
                Object value = invoke(target, method, new Object[0]);
                if (value instanceof Boolean booleanValue) {
                    return booleanValue;
                }
            }
        }
        return false;
    }

    private static Method findAccessor(Class<?> type, String name, boolean booleanAccessor) {
        for (Method method : type.getMethods()) {
            if (!isInstanceOperation(method) || method.getParameterCount() != 0) {
                continue;
            }
            if (!method.getName().equalsIgnoreCase(name)) {
                continue;
            }
            Class<?> returnType = wrap(method.getReturnType());
            boolean compatible = booleanAccessor
                    ? returnType == Boolean.class
                    : Number.class.isAssignableFrom(returnType);
            if (compatible) {
                return method;
            }
        }
        return null;
    }

    private static LongReading buildClockReading(ExecutionClock executionClock) {
        if (executionClock == null) {
            return System::nanoTime;
        }
        Method method = findReadingMethod(executionClock.getClass(), CLOCK_METHOD_NAMES, true);
        if (method == null) {
            return System::nanoTime;
        }
        if (wrap(method.getReturnType()) == Instant.class) {
            return () -> {
                Object value = invoke(executionClock, method, new Object[0]);
                if (value instanceof Instant instant) {
                    return instant.getEpochSecond() * 1_000_000_000L + instant.getNano();
                }
                return System.nanoTime();
            };
        }
        long scale = method.getName().toLowerCase(Locale.ROOT).contains("milli")
                ? 1_000_000L
                : 1L;
        return () -> {
            Object value = invoke(executionClock, method, new Object[0]);
            return value instanceof Number number
                    ? number.longValue() * scale
                    : System.nanoTime();
        };
    }

    private static LongReading buildMemoryReading(MemoryMeter memoryMeter) {
        if (memoryMeter == null) {
            return BaselineAlgorithmAnalyzer::usedMemoryFromRuntime;
        }
        Method method = findReadingMethod(memoryMeter.getClass(), MEMORY_METHOD_NAMES, false);
        if (method == null) {
            return BaselineAlgorithmAnalyzer::usedMemoryFromRuntime;
        }
        return () -> {
            Object value = invoke(memoryMeter, method, new Object[0]);
            return value instanceof Number number
                    ? number.longValue()
                    : usedMemoryFromRuntime();
        };
    }

    private static Method findReadingMethod(
            Class<?> type, List<String> preferredNames, boolean allowInstant) {
        List<Method> candidates = List.of(type.getMethods());
        for (String preferredName : preferredNames) {
            for (Method method : candidates) {
                if (method.getName().equalsIgnoreCase(preferredName)
                        && isCompatibleReading(method, allowInstant)) {
                    return method;
                }
            }
        }
        for (Method method : candidates) {
            if (isCompatibleReading(method, allowInstant)) {
                return method;
            }
        }
        return null;
    }

    private static boolean isCompatibleReading(Method method, boolean allowInstant) {
        if (!isInstanceOperation(method)
                || method.getParameterCount() != 0
                || method.getReturnType() == void.class) {
            return false;
        }
        Class<?> returnType = wrap(method.getReturnType());
        return Number.class.isAssignableFrom(returnType)
                || (allowInstant && returnType == Instant.class);
    }

    private static boolean isInstanceOperation(Method method) {
        return method.getDeclaringClass() != Object.class
                && !method.isSynthetic()
                && !method.isBridge()
                && !Modifier.isStatic(method.getModifiers());
    }

    private static Object invoke(Object target, Method method, Object[] arguments) {
        try {
            if (!method.canAccess(target)) {
                method.setAccessible(true);
            }
            return method.invoke(target, arguments);
        } catch (IllegalAccessException | SecurityException exception) {
            throw new IllegalStateException(
                    "No se pudo acceder a la operación " + method.getName()
                            + " del colaborador " + target.getClass().getSimpleName(),
                    exception);
        } catch (InvocationTargetException exception) {
            Throwable cause = exception.getCause();
            if (cause instanceof RuntimeException runtimeException) {
                throw runtimeException;
            }
            if (cause instanceof Error error) {
                throw error;
            }
            throw new IllegalStateException(
                    "El colaborador " + target.getClass().getSimpleName()
                            + " falló al ejecutar " + method.getName(),
                    cause);
        }
    }

    private static long usedMemoryFromRuntime() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory();
    }

    private static Class<?> wrap(Class<?> type) {
        if (!type.isPrimitive()) {
            return type;
        }
        if (type == long.class) {
            return Long.class;
        }
        if (type == int.class) {
            return Integer.class;
        }
        if (type == boolean.class) {
            return Boolean.class;
        }
        if (type == double.class) {
            return Double.class;
        }
        if (type == float.class) {
            return Float.class;
        }
        if (type == short.class) {
            return Short.class;
        }
        if (type == byte.class) {
            return Byte.class;
        }
        if (type == char.class) {
            return Character.class;
        }
        return type;
    }

    @FunctionalInterface
    private interface LongReading {
        long read();
    }
}