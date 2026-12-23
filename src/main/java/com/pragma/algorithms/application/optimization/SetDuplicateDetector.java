// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.pragma.algorithms.application.optimization;

import com.pragma.algorithms.domain.model.DuplicateDetectionResult;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Implementación lineal de detección de duplicados basada en {@link HashSet}.
 *
 * <p>Cada elemento se procesa como máximo una vez y el conteo de operaciones
 * representa las lecturas de la entrada, lo que permite comparar el
 * crecimiento del trabajo contra la línea base cuadrática.</p>
 */
public final class SetDuplicateDetector {

    /**
     * Recorre la muestra y retorna el primer valor cuya segunda aparición se
     * encuentra durante el recorrido.
     *
     * @param values identificadores a evaluar
     * @return resultado con el primer duplicado, si existe, y el trabajo realizado
     * @throws IllegalArgumentException si {@code values} o alguno de sus elementos es nulo
     */
    public DuplicateDetectionResult detect(List<Integer> values) {
      throw new UnsupportedOperationException("TODO(reto): detect");
    }
}