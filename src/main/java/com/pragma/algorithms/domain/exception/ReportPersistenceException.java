package com.pragma.algorithms.domain.exception;

/**
 * Excepción de dominio que señala un fallo al serializar o persistir un
 * informe.
 *
 * <p>Es una excepción no verificada porque los consumidores de la capa de
 * aplicación no pueden recuperar de forma segura una operación de
 * almacenamiento incompleta. Su propósito es uniformar los errores técnicos
 * sin ocultarlos: el mensaje describe la operación que falló y la causa
 * conserva la excepción original, como una {@code IOException} o un error de
 * serialización de Jackson.</p>
 *
 * <p>Mantener esta excepción en el dominio evita que los puertos de salida
 * expongan detalles de infraestructura y facilita que las pruebas verifiquen
 * tanto el diagnóstico como el encadenamiento causal.</p>
 */
public class ReportPersistenceException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Crea una excepción con un mensaje de diagnóstico cuando no existe una
     * causa técnica adicional que conservar.
     *
     * @param message descripción de la operación de persistencia fallida
     */
    public ReportPersistenceException(String message) {
        super(message);
    }

    /**
     * Crea una excepción asociada a la causa que originó el fallo, permitiendo
     * inspeccionar la traza técnica completa sin perder el contexto del
     * informe que se intentaba almacenar.
     *
     * @param message descripción de la operación de persistencia fallida
     * @param cause excepción original de serialización, conversión o escritura
     */
    public ReportPersistenceException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Crea una excepción directamente a partir de la causa original. Resulta
     * útil cuando la excepción técnica ya contiene un mensaje suficientemente
     * preciso y solo se necesita adaptarla al contrato del dominio.
     *
     * @param cause excepción original que impidió completar la persistencia
     */
    public ReportPersistenceException(Throwable cause) {
        super(cause);
    }
}