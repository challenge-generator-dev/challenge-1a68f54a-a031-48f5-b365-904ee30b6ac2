package com.pragma.algorithms.domain.model;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Resultado inmutable del análisis de frecuencias de una muestra de
 * identificadores. Conserva el conteo completo de cada valor, las modas
 * determinadas y el trabajo instrumentado del algoritmo.
 *
 * <p>La lista de modas puede estar vacía únicamente cuando no existen
 * frecuencias. Las colecciones expuestas son copias defensivas y no admiten
 * modificaciones, por lo que el informe puede compartirse entre la capa de
 * aplicación y los adaptadores de persistencia sin efectos laterales.</p>
 *
 * @param frequencies frecuencia absoluta de cada identificador observado
 * @param modes identificadores con la frecuencia máxima
 * @param operationCount operaciones realizadas durante el análisis
 */
public record FrequencyReport(
        Map<Integer, Integer> frequencies,
        List<Integer> modes,
        long operationCount) {

    public FrequencyReport {
        Objects.requireNonNull(frequencies, "frequencies no puede ser nulo");
        Objects.requireNonNull(modes, "modes no puede ser nulo");
        if (operationCount < 0) {
            throw new IllegalArgumentException(
                    "operationCount no puede ser negativo: " + operationCount);
        }
        for (Map.Entry<Integer, Integer> entry : frequencies.entrySet()) {
            if (entry.getKey() == null) {
                throw new IllegalArgumentException("frequencies no puede contener claves nulas");
            }
            if (entry.getValue() == null || entry.getValue() <= 0) {
                throw new IllegalArgumentException(
                        "frequencies solo admite conteos enteros positivos");
            }
        }
        for (Integer mode : modes) {
            if (mode == null) {
                throw new IllegalArgumentException("modes no puede contener valores nulos");
            }
            if (!frequencies.containsKey(mode)) {
                throw new IllegalArgumentException(
                        "toda moda debe existir en frequencies: " + mode);
            }
        }
        if (frequencies.isEmpty() && !modes.isEmpty()) {
            throw new IllegalArgumentException(
                    "una muestra sin frecuencias no puede declarar modas");
        }
        frequencies = Map.copyOf(frequencies);
        modes = List.copyOf(modes);
    }

    /**
     * Constructor de conveniencia para llamadores que ya conocen el tamaño de
     * la muestra. El tamaño se contrasta con la suma de frecuencias para
     * impedir informes internamente inconsistentes.
     *
     * @param frequencies frecuencia absoluta de cada identificador
     * @param modes identificadores con la frecuencia máxima
     * @param operationCount operaciones realizadas
     * @param inputSize cantidad de elementos procesados
     */
    public FrequencyReport(
            Map<Integer, Integer> frequencies,
            List<Integer> modes,
            long operationCount,
            int inputSize) {
        this(frequencies, modes, operationCount);
        if (inputSize < 0) {
            throw new IllegalArgumentException(
                    "inputSize no puede ser negativo: " + inputSize);
        }
        if (inputSize != inputSize()) {
            throw new IllegalArgumentException(
                    "inputSize no coincide con la suma de frequencies: " + inputSize);
        }
    }

    /**
     * Devuelve una moda representativa cuando existe. Si el informe conserva
     * varios valores empatados, se respeta el orden determinista de la lista.
     *
     * @return primera moda registrada o vacío cuando la muestra no tenía datos
     */
    public Optional<Integer> mode() {
        return modes.stream().findFirst();
    }

    /**
     * Indica si el análisis produjo al menos una moda.
     *
     * @return {@code true} cuando la lista de modas no está vacía
     */
    public boolean hasModes() {
        return !modes.isEmpty();
    }

    /**
     * Cantidad de valores distintos observados, sin contar repeticiones.
     *
     * @return número de entradas del mapa de frecuencias
     */
    public int distinctValueCount() {
        return frequencies.size();
    }

    /**
     * Reconstruye el tamaño de entrada a partir de las frecuencias, evitando
     * duplicar ese dato como estado del record.
     *
     * @return suma de todas las frecuencias
     */
    public int inputSize() {
        long total = frequencies.values().stream()
                .mapToLong(Integer::longValue)
                .sum();
        return Math.toIntExact(total);
    }

    /**
     * Consulta el conteo de un identificador sin exponer el mapa interno.
     *
     * @param value identificador consultado
     * @return frecuencia del identificador o cero si no fue observado
     */
    public int frequencyOf(int value) {
        return frequencies.getOrDefault(value, 0);
    }

    /**
     * Calcula el trabajo promedio instrumentado por elemento procesado.
     *
     * @return operaciones por elemento o cero cuando la muestra está vacía
     */
    public double operationsPerElement() {
        int size = inputSize();
        return size == 0 ? 0.0d : (double) operationCount / size;
    }

    /**
     * Indica si el informe corresponde a una muestra sin elementos.
     *
     * @return {@code true} cuando no hay frecuencias ni modas
     */
    public boolean isEmpty() {
        return frequencies.isEmpty();
    }
}