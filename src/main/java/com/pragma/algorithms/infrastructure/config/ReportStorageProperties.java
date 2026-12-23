package com.pragma.algorithms.infrastructure.config;

import java.nio.file.InvalidPathException;
import java.nio.file.Path;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

/**
 * Propiedades inmutables que configuran la persistencia de informes de análisis
 * y evaluación.
 *
 * <p>El adaptador de archivos recibe esta configuración mediante inyección de
 * dependencias, de modo que el dominio y la capa de aplicación no conocen rutas
 * del sistema operativo ni detalles de Spring.</p>
 *
 * @param outputDirectory directorio donde se escriben los informes JSON
 */
@ConfigurationProperties(prefix = "pragma.reports")
public record ReportStorageProperties(
        @DefaultValue(ReportStorageProperties.DEFAULT_OUTPUT_DIRECTORY)
        String outputDirectory) {

    /**
     * Ubicación relativa usada cuando la propiedad no está definida.
     */
    public static final String DEFAULT_OUTPUT_DIRECTORY = "reports/algorithms";

    /**
     * Valida y normaliza la ruta configurada antes de exponerla a los
     * adaptadores. Una construcción directa con {@code null} conserva el valor
     * por defecto; una cadena vacía o con caracteres inválidos se rechaza.
     */
    public ReportStorageProperties {
        if (outputDirectory == null) {
            outputDirectory = DEFAULT_OUTPUT_DIRECTORY;
        } else {
            outputDirectory = outputDirectory.trim();
        }

        if (outputDirectory.isEmpty()) {
            throw new IllegalArgumentException(
                    "pragma.reports.output-directory no puede estar vacío");
        }

        try {
            Path validatedPath = Path.of(outputDirectory).normalize();
            if (validatedPath.toString().isBlank()) {
                throw new IllegalArgumentException(
                        "pragma.reports.output-directory debe identificar un directorio");
            }
        } catch (InvalidPathException exception) {
            throw new IllegalArgumentException(
                    "pragma.reports.output-directory contiene una ruta inválida: "
                            + outputDirectory,
                    exception);
        }
    }

    /**
     * Obtiene el directorio como {@link Path} para que el adaptador de
     * infraestructura pueda crear carpetas y resolver archivos sin repetir la
     * conversión ni la validación.
     *
     * @return ruta validada del directorio de salida
     */
    public Path outputDirectoryPath() {
        return Path.of(outputDirectory);
    }
}