package com.pragma.algorithms.infrastructure.persistence;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pragma.algorithms.domain.model.Report;
import com.pragma.algorithms.domain.port.ReportFileWriter;
import com.pragma.algorithms.domain.port.ReportSink;
import com.pragma.algorithms.infrastructure.config.ReportStorageProperties;
import java.nio.file.Files;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

/**
 * Adaptador de salida que persiste los informes mediante serialización JSON.
 * La escritura física se delega en {@link ReportFileWriter}.
 */
@Component
public class FileReportAdapter implements ReportSink {

    private final ObjectMapper objectMapper;
    private final ReportFileWriter reportFileWriter;
    private final ReportStorageProperties storageProperties;

    public FileReportAdapter(
            ObjectMapper objectMapper,
            ReportFileWriter reportFileWriter,
            ReportStorageProperties storageProperties) {
        this.objectMapper = objectMapper;
        this.reportFileWriter = reportFileWriter;
        this.storageProperties = storageProperties;
    }

    @Override
    public void save(Report report) {
        // TODO(reto): serializar el informe con objectMapper, resolver el archivo destino con
        // storageProperties y delegar la escritura completa en reportFileWriter.
        // Envuelve los fallos de Jackson o de escritura en ReportPersistenceException,
        // conservando siempre la excepción original como causa.
        throw new UnsupportedOperationException("TODO(reto): implementar FileReportAdapter.save(Report)");
    }

    /**
     * Registra el proveedor de escritura de archivos que consume el adaptador.
     */
    @Configuration
    static class ReportFileWriterConfiguration {

        @Bean
        ReportFileWriter reportFileWriter() {
            return (destination, content) -> Files.writeString(destination, content);
        }
    }
}