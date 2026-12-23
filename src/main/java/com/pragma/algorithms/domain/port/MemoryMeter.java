package com.pragma.algorithms.domain.port;

/**
 * Puerto para observar la memoria utilizada durante una ejecución controlada.
 *
 * <p>El analizador toma una lectura antes y otra después de ejecutar el
 * algoritmo para estimar el costo de memoria de la línea base y de las
 * estructuras auxiliares. Al depender de este contrato, las pruebas pueden
 * sustituir la medición real de la JVM por valores deterministas y comprobar
 * tanto aumentos como liberaciones de memoria.</p>
 *
 * <p>El valor absoluto no es comparable entre procesos ni representa memoria
 * reservada exclusivamente por el algoritmo. Solo el delta entre lecturas
 * obtenidas con el mismo medidor durante una misma ejecución tiene sentido para
 * los informes. Por esa razón el contrato admite deltas negativos cuando la
 * memoria observada disminuye.</p>
 */
@FunctionalInterface
public interface MemoryMeter {

    /**
     * Lee la cantidad de bytes actualmente utilizados según la fuente de
     * memoria configurada.
     *
     * @return bytes usados, nunca negativos
     * @throws IllegalStateException si la fuente de memoria no puede entregar una lectura válida
     */
    long usedBytes();

    /**
     * Calcula la variación de memoria respecto de una lectura previa.
     *
     * <p>Un resultado positivo indica crecimiento de memoria utilizada y uno
     * negativo indica liberación neta. No se fuerza el valor a cero porque esa
     * información es relevante al comparar implementaciones.</p>
     *
     * @param previousBytes lectura obtenida antes de la operación medida
     * @return diferencia entre la lectura actual y la anterior; puede ser negativa
     * @throws IllegalArgumentException si {@code previousBytes} es negativo
     */
    default long deltaSince(long previousBytes) {
        if (previousBytes < 0) {
            throw new IllegalArgumentException("previousBytes no puede ser negativo: " + previousBytes);
        }
        return usedBytes() - previousBytes;
    }

    /**
     * Obtiene una variación no negativa para escenarios donde solo interesa el
     * crecimiento atribuible a estructuras auxiliares retenidas.
     *
     * @param previousBytes lectura obtenida antes de la operación medida
     * @return delta positivo, o cero cuando la memoria no aumentó
     * @throws IllegalArgumentException si {@code previousBytes} es negativo
     */
    default long nonNegativeDeltaSince(long previousBytes) {
        return Math.max(0L, deltaSince(previousBytes));
    }
}