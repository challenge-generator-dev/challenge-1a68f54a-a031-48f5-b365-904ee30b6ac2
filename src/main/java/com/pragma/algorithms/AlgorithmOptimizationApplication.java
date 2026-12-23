package com.pragma.algorithms;

import com.pragma.algorithms.infrastructure.config.ReportStorageProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Punto de entrada de la aplicación de análisis y optimización de algoritmos.
 *
 * <p>Registra explícitamente las propiedades de almacenamiento para que el
 * adaptador de persistencia reciba una configuración validada por Spring. La
 * clase no implementa {@code ApplicationRunner} ni {@code CommandLineRunner}:
 * arrancar el contexto únicamente prepara la infraestructura y nunca ejecuta
 * benchmarks, análisis ni escrituras de informes de forma automática.</p>
 */
@SpringBootApplication
@EnableConfigurationProperties(ReportStorageProperties.class)
public class AlgorithmOptimizationApplication {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(AlgorithmOptimizationApplication.class);

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(
                AlgorithmOptimizationApplication.class, args);
        ReportStorageProperties storageProperties =
                context.getBean(ReportStorageProperties.class);
        LOGGER.info(
                "Contexto de algoritmos iniciado; directorio de informes: {}",
                storageProperties.outputDirectoryPath());
    }
}