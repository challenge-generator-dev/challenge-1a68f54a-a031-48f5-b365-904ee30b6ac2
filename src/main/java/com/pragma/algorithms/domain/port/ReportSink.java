package com.pragma.algorithms.domain.port;

import com.pragma.algorithms.domain.model.Report;

/**
 * Puerto de salida responsable de persistir los informes generados por el
 * sistema.
 *
 * <p>La capa de aplicación depende únicamente de este contrato: desconoce el
 * formato de serialización, la ubicación física de los archivos y el mecanismo
 * concreto de escritura. Esa independencia permite sustituir el almacenamiento
 * real por un doble en memoria durante las pruebas y mantiene el dominio libre
 * de dependencias tecnológicas.</p>
 */
public interface ReportSink {

    /**
     * Persiste un informe completo y garantiza que sus datos esenciales queden
     * disponibles para una consulta posterior.
     *
     * <p>La implementación debe serializar el informe sin alterar su identidad,
     * su fecha de generación ni sus métricas. Los errores de acceso, conversión
     * o escritura se reportan como una excepción de persistencia que conserve
     * la causa técnica original.</p>
     *
     * @param report informe de análisis o evaluación que se desea almacenar
     * @throws IllegalArgumentException si el informe recibido es {@code null}
     * @throws ReportPersistenceException si el informe no puede persistirse
     */
    void save(Report report);
}