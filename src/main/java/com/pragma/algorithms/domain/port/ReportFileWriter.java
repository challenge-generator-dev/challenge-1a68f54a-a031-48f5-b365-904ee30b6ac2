package com.pragma.algorithms.domain.port;

import java.io.IOException;
import java.nio.file.Path;

/**
 * Puerto cliente para la escritura de contenido textual en un destino
 * persistente.
 *
 * <p>El adaptador de infraestructura utiliza este contrato después de
 * serializar un informe. Al expresar el destino como {@link Path} y propagar
 * {@link IOException}, la operación conserva la semántica del sistema de
 * archivos sin obligar a la aplicación a conocer clases concretas como
 * {@code Files}, escritores con búfer o clientes de almacenamiento remoto.</p>
 *
 * <p>Un doble en memoria puede implementar el mismo contrato para verificar
 * nombres de archivo, contenido y propagación de errores sin escribir en disco.
 * Por tanto, las pruebas de persistencia no requieren directorios temporales ni
 * acceso real al sistema operativo.</p>
 */
public interface ReportFileWriter {

    /**
     * Escribe el contenido completo en el destino indicado, reemplazando el
     * archivo existente cuando las reglas del adaptador así lo establezcan.
     *
     * <p>La operación es deliberadamente de bajo nivel: la creación de
     * directorios, la resolución de rutas y la traducción de errores de entrada
     * y salida corresponden a la implementación de infraestructura.</p>
     *
     * @param destination ruta del archivo que recibirá el contenido
     * @param content representación textual completa que debe escribirse
     * @throws IOException si el destino no es accesible o la escritura falla
     */
    void write(Path destination, String content) throws IOException;
}