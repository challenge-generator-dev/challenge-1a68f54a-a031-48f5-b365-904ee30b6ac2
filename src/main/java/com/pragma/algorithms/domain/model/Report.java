package com.pragma.algorithms.domain.model;

import java.time.Instant;
import java.util.Objects;

/**
 * Contrato común de los informes persistibles del sistema.
 *
 * <p>El puerto de persistencia trabaja contra esta abstracción para serializar
 * tanto análisis de la línea base como evaluaciones de optimización sin
 * conocer sus implementaciones concretas. Cada informe conserva una identidad
 * estable y la marca temporal de generación.</p>
 */
public interface Report {

    /**
     * Identificador único y estable del informe, usado como clave lógica en el
     * almacenamiento de archivos.
     *
     * @return identificador no nulo y no vacío
     */
    String reportId();

    /**
     * Instante en el que se generó el informe.
     *
     * @return marca temporal no nula
     */
    Instant generatedAt();

    /**
     * Nombre simple del tipo de informe; permite al adaptador de persistencia
     * clasificar archivos sin recurrir a {@code instanceof} sobre cada record.
     *
     * @return nombre de la clase concreta que implementa el contrato
     */
    default String reportType() {
        return getClass().getSimpleName();
    }

    /**
     * Indica si el informe fue generado antes del instante de referencia,
     * útil para depurar reportes obsoletos en el almacenamiento.
     *
     * @param reference instante contra el cual comparar
     * @return {@code true} si {@link #generatedAt()} es estrictamente anterior
     */
    default boolean wasGeneratedBefore(Instant reference) {
        Objects.requireNonNull(reference, "reference no puede ser nulo");
        return generatedAt().isBefore(reference);
    }

    /**
     * Validación compartida por las implementaciones: identidad y fecha deben
     * estar presentes para que el informe sea persistible.
     *
     * @param reportId identificador a validar
     * @param generatedAt fecha de generación a validar
     */
    static void validateIdentity(String reportId, Instant generatedAt) {
        Objects.requireNonNull(reportId, "reportId no puede ser nulo");
        Objects.requireNonNull(generatedAt, "generatedAt no puede ser nulo");
        if (reportId.isBlank()) {
            throw new IllegalArgumentException("reportId no puede estar vacío");
        }
    }
}