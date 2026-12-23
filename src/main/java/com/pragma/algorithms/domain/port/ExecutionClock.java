package com.pragma.algorithms.domain.port;

/**
 * Puerto de lectura monotónica del tiempo usado por las mediciones del reto.
 *
 * <p>El dominio depende de esta abstracción en lugar de invocar directamente
 * {@link System#nanoTime()}, de modo que las pruebas puedan inyectar relojes
 * deterministas y verificar el cálculo de duraciones sin esperar tiempos reales
 * ni producir resultados intermitentes. Una lectura representa un instante
 * relativo, no una fecha: solo las diferencias entre dos lecturas del mismo
 * reloj tienen significado.</p>
 *
 * <p>Las implementaciones deben ser seguras para lecturas consecutivas dentro
 * del mismo hilo y no deben realizar operaciones bloqueantes. El contrato no
 * exige resolución de nanosegundos real, únicamente una fuente consistente
 * durante toda la ejecución del benchmark.</p>
 */
@FunctionalInterface
public interface ExecutionClock {

    /**
     * Obtiene la lectura monotónica actual en nanosegundos.
     *
     * @return instante relativo provisto por el reloj
     */
    long nanoTime();

    /**
     * Calcula la duración transcurrida entre una lectura inicial y el instante
     * actual del mismo reloj.
     *
     * <p>Una lectura final anterior a la inicial indica una fuente de tiempo
     * inválida o mezclada; en ese caso se informa el error en lugar de registrar
     * una duración negativa que contaminaría el informe.</p>
     *
     * @param startNanos lectura inicial obtenida de este reloj
     * @return nanosegundos transcurridos, nunca negativos
     * @throws IllegalArgumentException si el reloj retrocede respecto de la lectura inicial
     */
    default long elapsedNanosSince(long startNanos) {
        return nanosBetween(startNanos, nanoTime());
    }

    /**
     * Calcula una duración acotada entre dos lecturas compatibles.
     *
     * <p>Este método concentra la validación para que los adaptadores de
     * infraestructura y los dobles de prueba compartan exactamente la misma
     * regla de medición.</p>
     *
     * @param startNanos lectura inicial
     * @param endNanos lectura final
     * @return diferencia no negativa entre ambas lecturas
     * @throws IllegalArgumentException si {@code endNanos} es anterior a {@code startNanos}
     */
    default long nanosBetween(long startNanos, long endNanos) {
        if (endNanos < startNanos) {
            throw new IllegalArgumentException(
                    "La lectura final no puede ser anterior a la inicial: " + endNanos + " < " + startNanos);
        }
        return endNanos - startNanos;
    }
}