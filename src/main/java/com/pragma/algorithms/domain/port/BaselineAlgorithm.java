package com.pragma.algorithms.domain.port;

import com.pragma.algorithms.domain.model.AlgorithmSample;
import com.pragma.algorithms.domain.model.BaselineExecution;

/**
 * Puerto de entrada que ejecuta una muestra de identificadores con el algoritmo
 * de referencia y devuelve una medición controlada de su costo.
 *
 * <p>La abstracción permite sustituir la implementación cuadrática usada como
 * línea base por una variante optimizada sin cambiar el analizador ni el resto
 * del flujo de evaluación. Las implementaciones deben ser deterministas: para
 * una misma muestra, el conteo de comparaciones y el resultado funcional no
 * pueden depender del reloj, del orden de ejecución de otros algoritmos ni de
 * estado mutable compartido entre invocaciones.</p>
 *
 * <p>El puerto pertenece al dominio y por tanto no conoce detalles de Spring,
 * benchmarks, persistencia ni instrumentación concreta. Los adaptadores son
 * responsables de recorrer la muestra, contar el trabajo relevante y señalar si
 * existe al menos un identificador duplicado.</p>
 */
@FunctionalInterface
public interface BaselineAlgorithm {

    /**
     * Procesa la muestra completa y devuelve las comparaciones instrumentadas
     * junto con el resultado funcional de la detección de duplicados.
     *
     * <p>La muestra ya garantiza que no contiene identificadores nulos y que su
     * lista interna es inmutable. Aun así, la implementación debe rechazar una
     * referencia nula para evitar mediciones incompletas o resultados
     * silenciosamente incorrectos.</p>
     *
     * @param sample muestra inmutable de identificadores a evaluar
     * @return ejecución controlada con el trabajo y el resultado observados
     * @throws NullPointerException si {@code sample} es nulo
     */
    BaselineExecution execute(AlgorithmSample sample);
}