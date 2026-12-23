# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/com/pragma/algorithms/application/optimization/SetDuplicateDetector.java` — La pieza p3 (fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/com/pragma/algorithms/application/optimization/MapFrequencyAnalyzer.java` — La pieza p4 (fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).

## Herramientas

- **Cálculo Big O**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Lo que le falta a este proyecto

Esto NO lo tenes que adivinar: salio de comparar el proyecto contra la arquitectura declarada del reto y de un analisis estatico del codigo. Completalo TODO.

### Referencias colgando en el codigo que si esta

Cada una rompe la compilacion:

- `src/main/java/com/pragma/algorithms/application/analysis/BaselineAlgorithmAnalyzer.java` — `LongReading.read`: Se invoca `read` sobre `LongReading`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- `src/main/java/com/pragma/algorithms/application/analysis/BaselineAlgorithmAnalyzer.java` — `BaselineAlgorithm.getClass`: Se invoca `getClass` sobre `BaselineAlgorithm`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- `src/main/java/com/pragma/algorithms/application/analysis/BaselineAlgorithmAnalyzer.java` — `ExecutionClock.getClass`: Se invoca `getClass` sobre `ExecutionClock`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- `src/main/java/com/pragma/algorithms/application/analysis/BaselineAlgorithmAnalyzer.java` — `MemoryMeter.getClass`: Se invoca `getClass` sobre `MemoryMeter`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- `src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java` — `AnalysisReport.isEmpty`: Se invoca `isEmpty` sobre `AnalysisReport`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- `src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java` — `AnalysisReport.keySet`: Se invoca `keySet` sobre `AnalysisReport`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- `src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java` — `AnalysisReport.meanOperations`: Se invoca `meanOperations` sobre `AnalysisReport`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- `src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java` — `AnalysisReport.meanMemoryBytes`: Se invoca `meanMemoryBytes` sobre `AnalysisReport`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- `src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java` — `AnalysisReport.meanElapsedNanos`: Se invoca `meanElapsedNanos` sobre `AnalysisReport`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- `src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java` — `AnalysisReport.repetitions`: Se invoca `repetitions` sobre `AnalysisReport`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2

### Brecha de conocimiento
CONSTRUYE algoritmos eficientes, reconociendo los límites y costo computacional del código que construye.

### Reto
- Tema: Algoritmos eficientes
- Seniority: advanced-l2
- Tipo: practical
- Título: Optimización de algoritmos en Java
- Tiempo estimado: 12 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 2: Implementación de algoritmos eficientes — objetivo: Reemplazar los algoritmos ineficientes con versiones más eficientes utilizando Set y Map. — entregable (NO resolver): Código fuente de los algoritmos mejorados y pruebas unitarias que verifican su funcionalidad y eficiencia.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>com.fasterxml.jackson.core</groupId>
            <artifactId>jackson-databind</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/model/AlgorithmSample.java ===
package com.pragma.algorithms.domain.model;

import java.util.List;
import java.util.Objects;

/**
 * Muestra inmutable de identificadores de transacciones sobre la que se ejecuta
 * un algoritmo de detección de duplicados o de frecuencias.
 *
 * <p>El componente {@code values} se copia de forma defensiva en el constructor
 * compacto: ninguna mutación posterior de la lista original puede alterar la
 * muestra, lo que garantiza mediciones reproducibles entre la línea base y las
 * implementaciones optimizadas.</p>
 *
 * @param algorithmId identificador lógico del algoritmo evaluado; no puede ser nulo ni vacío
 * @param values identificadores de transacciones de la muestra; no puede ser nulo ni contener nulos
 */
public record AlgorithmSample(String algorithmId, List<String> values) {

    public AlgorithmSample {
        Objects.requireNonNull(algorithmId, "algorithmId no puede ser nulo");
        Objects.requireNonNull(values, "values no puede ser nulo");
        if (algorithmId.isBlank()) {
            throw new IllegalArgumentException("algorithmId no puede estar vacío");
        }
        if (values.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("values no puede contener identificadores nulos");
        }
        values = List.copyOf(values);
    }

    /**
     * Tamaño de entrada efectivo usado por los analizadores para estimar el
     * crecimiento del trabajo del algoritmo.
     *
     * @return cantidad de identificadores en la muestra
     */
    public int inputSize() {
        return values.size();
    }

    /**
     * Indica si la muestra no contiene elementos, caso borde que los
     * algoritmos deben resolver sin comparaciones ni accesos innecesarios.
     *
     * @return {@code true} cuando la muestra está vacía
     */
    public boolean isEmpty() {
        return values.isEmpty();
    }

    /**
     * Crea una submuestra con los primeros {@code size} elementos, útil para
     * construir las series de tamaños de entrada de los benchmarks.
     *
     * @param size cantidad de elementos a conservar
     * @return nueva muestra inmutable con el mismo identificador de algoritmo
     */
    public AlgorithmSample truncateTo(int size) {
        if (size < 0 || size > values.size()) {
            throw new IllegalArgumentException("size fuera del rango de la muestra: " + size);
        }
        return new AlgorithmSample(algorithmId, values.subList(0, size));
    }
}

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/model/AlgorithmMetrics.java ===
package com.pragma.algorithms.domain.model;

import java.util.Objects;

/**
 * Métricas inmutables capturadas en una ejecución controlada de un algoritmo
 * para un tamaño de entrada concreto.
 *
 * <p>Las comparaciones y el tiempo transcurrido representan trabajo y costo;
 * el delta de memoria puede ser negativo cuando la estructura auxiliar se
 * libera antes de la lectura final, por lo que solo se validan como no
 * negativos el tamaño de entrada, las comparaciones y el tiempo.</p>
 *
 * @param algorithmId identificador del algoritmo medido
 * @param inputSize cantidad de elementos procesados
 * @param comparisonCount comparaciones o accesos instrumentados
 * @param elapsedNanos tiempo de ejecución en nanosegundos según el reloj del sistema
 * @param memoryBytesDelta variación de memoria atribuida a la ejecución
 */
public record AlgorithmMetrics(
        String algorithmId,
        int inputSize,
        long comparisonCount,
        long elapsedNanos,
        long memoryBytesDelta) {

    public AlgorithmMetrics {
        Objects.requireNonNull(algorithmId, "algorithmId no puede ser nulo");
        if (algorithmId.isBlank()) {
            throw new IllegalArgumentException("algorithmId no puede estar vacío");
        }
        if (inputSize < 0) {
            throw new IllegalArgumentException("inputSize no puede ser negativo: " + inputSize);
        }
        if (comparisonCount < 0) {
            throw new IllegalArgumentException("comparisonCount no puede ser negativo: " + comparisonCount);
        }
        if (elapsedNanos < 0) {
            throw new IllegalArgumentException("elapsedNanos no puede ser negativo: " + elapsedNanos);
        }
    }

    /**
     * Trabajo por elemento procesado; permite comparar de forma determinista
     * la línea base con las implementaciones optimizadas sin depender del reloj.
     *
     * @return comparaciones promedio por elemento, o cero si la entrada está vacía
     */
    public double comparisonsPerElement() {
        return inputSize == 0 ? 0.0d : (double) comparisonCount / inputSize;
    }

    /**
     * Tiempo promedio por elemento en nanosegundos, usado únicamente como
     * señal complementaria en los informes.
     *
     * @return nanosegundos por elemento, o cero si la entrada está vacía
     */
    public double nanosPerElement() {
        return inputSize == 0 ? 0.0d : (double) elapsedNanos / inputSize;
    }

    /**
     * Calcula el factor de reducción de trabajo respecto de otra medición del
     * mismo tamaño de entrada.
     *
     * @param baseline medición de referencia
     * @return factor {@code baseline / actual}; 1.0 cuando no hay trabajo comparable
     */
    public double workReductionFactorAgainst(AlgorithmMetrics baseline) {
        Objects.requireNonNull(baseline, "baseline no puede ser nulo");
        if (baseline.inputSize() != inputSize) {
            throw new IllegalArgumentException("Las métricas deben compartir inputSize para compararse");
        }
        if (comparisonCount == 0L) {
            return baseline.comparisonCount() == 0L ? 1.0d : Double.POSITIVE_INFINITY;
        }
        return (double) baseline.comparisonCount() / comparisonCount;
    }
}

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/model/BaselineExecution.java ===
package com.pragma.algorithms.domain.model;

/**
 * Resultado controlado de una ejecución del algoritmo de referencia, cuyo
 * comportamiento cuadrático sirve como punto de comparación para las
 * implementaciones optimizadas.
 *
 * <p>Además del conteo de comparaciones instrumentadas conserva si se halló un
 * duplicado, de modo que las pruebas puedan verificar equivalencia funcional
 * entre la línea base y la solución del participante.</p>
 *
 * @param comparisonCount comparaciones par a par ejecutadas por la línea base
 * @param duplicateFound {@code true} si la línea base detectó al menos un duplicado
 */
public record BaselineExecution(long comparisonCount, boolean duplicateFound) {

    public BaselineExecution {
        if (comparisonCount < 0) {
            throw new IllegalArgumentException("comparisonCount no puede ser negativo: " + comparisonCount);
        }
    }

    /**
     * Trabajo esperado para una comparación par a par completa de {@code n}
     * elementos: {@code n * (n - 1) / 2}. Sirve para contrastar la medición
     * contra la cota teórica O(n²) de la línea base.
     *
     * @param inputSize tamaño de la muestra evaluada
     * @return número máximo de comparaciones entre pares distintos
     */
    public static long quadraticComparisonBound(int inputSize) {
        if (inputSize < 0) {
            throw new IllegalArgumentException("inputSize no puede ser negativo: " + inputSize);
        }
        return (long) inputSize * (inputSize - 1L) / 2L;
    }

    /**
     * Verifica si la ejecución respetó la cota cuadrática esperada, con un
     * margen para implementaciones que cortan temprano al hallar duplicados.
     *
     * @param inputSize tamaño de la muestra evaluada
     * @return {@code true} si el conteo no supera la cota teórica
     */
    public boolean respectsQuadraticBound(int inputSize) {
        return comparisonCount <= quadraticComparisonBound(inputSize);
    }

    /**
     * Compara el resultado funcional con el de una implementación optimizada
     * sin acoplar la línea base al tipo de salida del detector.
     *
     * @param optimizedDuplicateFound resultado de la implementación optimizada
     * @return {@code true} si ambos algoritmos coinciden en la presencia de duplicados
     */
    public boolean matchesOptimizedOutcome(boolean optimizedDuplicateFound) {
        return duplicateFound == optimizedDuplicateFound;
    }
}

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/model/Report.java ===
package com.pragma.algorithms.domain.model;

import java.time.Instant;
import java.util.Objects;

/**
 * Contrato común de los informes persistibles del sistema.
 *
 * <p>El puerto de persistencia trabaja contra esta abstracción para serializar
 * tanto análisis de la línea base como evaluaciones de optimización sin
 * conocer sus implementaciones concretas. Cada informe conserva una identidad
 * estable y la marca temporal de generación.</p>
 */
public interface Report {

    /**
     * Identificador único y estable del informe, usado como clave lógica en el
     * almacenamiento de archivos.
     *
     * @return identificador no nulo y no vacío
     */
    String reportId();

    /**
     * Instante en el que se generó el informe.
     *
     * @return marca temporal no nula
     */
    Instant generatedAt();

    /**
     * Nombre simple del tipo de informe; permite al adaptador de persistencia
     * clasificar archivos sin recurrir a {@code instanceof} sobre cada record.
     *
     * @return nombre de la clase concreta que implementa el contrato
     */
    default String reportType() {
        return getClass().getSimpleName();
    }

    /**
     * Indica si el informe fue generado antes del instante de referencia,
     * útil para depurar reportes obsoletos en el almacenamiento.
     *
     * @param reference instante contra el cual comparar
     * @return {@code true} si {@link #generatedAt()} es estrictamente anterior
     */
    default boolean wasGeneratedBefore(Instant reference) {
        Objects.requireNonNull(reference, "reference no puede ser nulo");
        return generatedAt().isBefore(reference);
    }

    /**
     * Validación compartida por las implementaciones: identidad y fecha deben
     * estar presentes para que el informe sea persistible.
     *
     * @param reportId identificador a validar
     * @param generatedAt fecha de generación a validar
     */
    static void validateIdentity(String reportId, Instant generatedAt) {
        Objects.requireNonNull(reportId, "reportId no puede ser nulo");
        Objects.requireNonNull(generatedAt, "generatedAt no puede ser nulo");
        if (reportId.isBlank()) {
            throw new IllegalArgumentException("reportId no puede estar vacío");
        }
    }
}

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/model/AnalysisReport.java ===
package com.pragma.algorithms.domain.model;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Informe de la fase de análisis: consolida las métricas de la línea base por
 * tamaño de entrada, la complejidad estimada y las áreas de mejora detectadas.
 *
 * <p>Las colecciones se copian de forma defensiva para que el informe sea
 * seguro de persistir y de compartir entre el analizador, el evaluador y el
 * adaptador de archivos sin riesgo de modificaciones accidentales.</p>
 *
 * @param reportId identificador único del informe
 * @param algorithmId algoritmo analizado
 * @param generatedAt instante de generación
 * @param metrics métricas ordenadas por tamaño de entrada
 * @param estimatedComplexity complejidad estimada, por ejemplo {@code O(n^2)}
 * @param improvementAreas oportunidades de mejora identificadas
 */
public record AnalysisReport(
        String reportId,
        String algorithmId,
        Instant generatedAt,
        List<AlgorithmMetrics> metrics,
        String estimatedComplexity,
        List<String> improvementAreas) implements Report {

    public AnalysisReport {
        Report.validateIdentity(reportId, generatedAt);
        Objects.requireNonNull(algorithmId, "algorithmId no puede ser nulo");
        Objects.requireNonNull(metrics, "metrics no puede ser nulo");
        Objects.requireNonNull(estimatedComplexity, "estimatedComplexity no puede ser nulo");
        Objects.requireNonNull(improvementAreas, "improvementAreas no puede ser nulo");
        if (algorithmId.isBlank()) {
            throw new IllegalArgumentException("algorithmId no puede estar vacío");
        }
        if (estimatedComplexity.isBlank()) {
            throw new IllegalArgumentException("estimatedComplexity no puede estar vacío");
        }
        if (metrics.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("metrics no puede contener elementos nulos");
        }
        if (improvementAreas.stream().anyMatch(area -> area == null || area.isBlank())) {
            throw new IllegalArgumentException("improvementAreas no puede contener textos nulos o vacíos");
        }
        metrics = List.copyOf(metrics);
        improvementAreas = List.copyOf(improvementAreas);
    }

    /**
     * Recupera la métrica asociada a un tamaño de entrada concreto.
     *
     * @param inputSize tamaño buscado
     * @return métrica encontrada, o vacío si ese tamaño no fue medido
     */
    public Optional<AlgorithmMetrics> metricForInputSize(int inputSize) {
        return metrics.stream()
                .filter(metric -> metric.inputSize() == inputSize)
                .findFirst();
    }

    /**
     * Suma el trabajo instrumentado de todas las ejecuciones del análisis.
     *
     * @return total de comparaciones registradas
     */
    public long totalComparisons() {
        return metrics.stream().mapToLong(AlgorithmMetrics::comparisonCount).sum();
    }

    /**
     * Obtiene el mayor tamaño de entrada medido, útil para verificar que el
     * benchmark cubrió el volumen objetivo del sistema financiero.
     *
     * @return tamaño máximo, o cero si no hay métricas
     */
    public int largestInputSize() {
        return metrics.stream().mapToInt(AlgorithmMetrics::inputSize).max().orElse(0);
    }

    /**
     * Indica si el informe contiene oportunidades de mejora accionables.
     *
     * @return {@code true} cuando hay al menos un área registrada
     */
    public boolean hasImprovementAreas() {
        return !improvementAreas.isEmpty();
    }

    /**
     * Devuelve una copia del informe con un área de mejora adicional,
     * preservando la inmutabilidad del record.
     *
     * @param area descripción de la mejora
     * @return nuevo informe con el área incorporada
     */
    public AnalysisReport withImprovementArea(String area) {
        Objects.requireNonNull(area, "area no puede ser nulo");
        if (area.isBlank()) {
            throw new IllegalArgumentException("area no puede estar vacío");
        }
        List<String> updated = new java.util.ArrayList<>(improvementAreas);
        updated.add(area);
        return new AnalysisReport(reportId, algorithmId, generatedAt, metrics, estimatedComplexity, updated);
    }
}

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/model/DuplicateDetectionResult.java ===
package com.pragma.algorithms.domain.model;

import java.util.Optional;

/**
 * Resultado de una detección de duplicados con trabajo instrumentado.
 *
 * <p>La ausencia de duplicados se representa con {@link Optional#empty()} en
 * lugar de valores centinela ambiguos como cadenas vacías o índices negativos.
 * El conteo de operaciones permite comparar el costo real de la línea base
 * O(n²) contra la solución esperada O(n) basada en {@code HashSet}.</p>
 *
 * @param duplicateFound {@code true} si se encontró al menos un identificador repetido
 * @param firstDuplicate primer identificador duplicado hallado, si existe
 * @param operationCount operaciones instrumentadas durante la detección
 * @param inputSize cantidad de identificadores evaluados
 */
public record DuplicateDetectionResult(
        boolean duplicateFound,
        Optional<String> firstDuplicate,
        long operationCount,
        int inputSize) {

    public DuplicateDetectionResult {
        if (firstDuplicate == null) {
            throw new IllegalArgumentException("firstDuplicate no puede ser nulo; use Optional.empty()");
        }
        if (operationCount < 0) {
            throw new IllegalArgumentException("operationCount no puede ser negativo: " + operationCount);
        }
        if (inputSize < 0) {
            throw new IllegalArgumentException("inputSize no puede ser negativo: " + inputSize);
        }
        if (duplicateFound && firstDuplicate.isEmpty()) {
            throw new IllegalArgumentException("duplicateFound exige informar firstDuplicate");
        }
        if (!duplicateFound && firstDuplicate.isPresent()) {
            throw new IllegalArgumentException("firstDuplicate debe estar vacío cuando no hay duplicados");
        }
        if (firstDuplicate.isPresent() && firstDuplicate.get().isBlank()) {
            throw new IllegalArgumentException("firstDuplicate no puede ser un identificador vacío");
        }
    }

    /**
     * Fábrica para el caso sin duplicados, que evita que cada implementación
     * construya manualmente el {@link Optional} vacío.
     *
     * @param operationCount operaciones ejecutadas
     * @param inputSize elementos evaluados
     * @return resultado consistente sin duplicado
     */
    public static DuplicateDetectionResult noDuplicates(long operationCount, int inputSize) {
        return new DuplicateDetectionResult(false, Optional.empty(), operationCount, inputSize);
    }

    /**
     * Fábrica para el caso con duplicado localizado.
     *
     * @param transactionId identificador repetido
     * @param operationCount operaciones ejecutadas
     * @param inputSize elementos evaluados
     * @return resultado consistente con duplicado
     */
    public static DuplicateDetectionResult withDuplicate(
            String transactionId, long operationCount, int inputSize) {
        return new DuplicateDetectionResult(true, Optional.of(transactionId), operationCount, inputSize);
    }

    /**
     * Trabajo promedio por elemento, usado para contrastar el crecimiento
     * lineal esperado frente al cuadrático de la línea base.
     *
     * @return operaciones por elemento, o cero si la entrada está vacía
     */
    public double operationsPerElement() {
        return inputSize == 0 ? 0.0d : (double) operationCount / inputSize;
    }
}

// === ARCHIVO: src/main/java/com/pragma/algorithms/application/analysis/BaselineAlgorithmAnalyzer.java ===
package com.pragma.algorithms.application.analysis;

import com.pragma.algorithms.domain.model.AlgorithmMetrics;
import com.pragma.algorithms.domain.model.AlgorithmSample;
import com.pragma.algorithms.domain.model.AnalysisReport;
import com.pragma.algorithms.domain.model.BaselineExecution;
import com.pragma.algorithms.domain.port.BaselineAlgorithm;
import com.pragma.algorithms.domain.port.ExecutionClock;
import com.pragma.algorithms.domain.port.MemoryMeter;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

/**
 * Analiza el costo computacional de la línea base ejecutándola sobre una serie
 * homogénea de muestras y consolidando métricas comparables por tamaño.
 *
 * <p>La clase pertenece a la capa de aplicación: orquesta los puertos del
 * dominio sin conocer sus implementaciones de infraestructura. La estimación
 * de crecimiento se apoya en los conteos deterministas de comparaciones, no en
 * los tiempos de reloj, de modo que las pruebas puedan reproducirla con dobles
 * de costo conocido.</p>
 */
public final class BaselineAlgorithmAnalyzer {

    private static final List<String> BASELINE_METHOD_NAMES = List.of(
            "execute", "run", "apply", "analyze", "evaluate", "measure", "detect",
            "executebaseline", "runbaseline", "baseline", "process");

    private static final List<String> CLOCK_METHOD_NAMES = List.of(
            "nanotime", "nownanos", "currentnanos", "currenttimenanos", "readnanos",
            "currenttimemillis", "currenttime", "nano", "read", "sample", "value",
            "getaslong", "now", "get", "measure");

    private static final List<String> MEMORY_METHOD_NAMES = List.of(
            "usedmemorybytes", "currentusedmemorybytes", "usedbytes", "currentusedbytes",
            "usedmemory", "currentusedmemory", "currentusage", "used", "usage",
            "readbytes", "read", "sample", "value", "getusedbytes", "getusedmemorybytes",
            "getaslong", "get", "measure");

    private final LongReading clockReading;
    private final LongReading memoryReading;

    public BaselineAlgorithmAnalyzer(ExecutionClock executionClock, MemoryMeter memoryMeter) {
        this.clockReading = buildClockReading(executionClock);
        this.memoryReading = buildMemoryReading(memoryMeter);
    }

    public BaselineAlgorithmAnalyzer() {
        this(null, null);
    }

    /**
     * Ejecuta la línea base para cada muestra válida y construye el informe de
     * análisis con métricas por tamaño, complejidad estimada y áreas de mejora.
     *
     * @param samples muestras homogéneas que cubren tamaños comparables
     * @param baseline algoritmo de referencia que se desea medir
     * @return informe completo; nunca un resultado parcial
     * @throws IllegalArgumentException si las muestras no admiten una comparación válida
     */
    public AnalysisReport analyze(List<AlgorithmSample> samples, BaselineAlgorithm baseline) {
        List<AlgorithmSample> orderedSamples = validateSamples(samples);
        if (baseline == null) {
            throw new IllegalArgumentException("La línea base no puede ser nula");
        }

        String algorithmId = orderedSamples.get(0).algorithmId();
        List<AlgorithmMetrics> metrics = new ArrayList<>(orderedSamples.size());
        for (AlgorithmSample sample : orderedSamples) {
            metrics.add(measureSample(sample, baseline, algorithmId));
        }

        String estimatedComplexity = estimateComplexity(metrics);
        return new AnalysisReport(
                "analysis-" + algorithmId + "-" + UUID.randomUUID(),
                algorithmId,
                Instant.now(),
                List.copyOf(metrics),
                estimatedComplexity,
                improvementAreas());
    }

    private static List<AlgorithmSample> validateSamples(List<AlgorithmSample> samples) {
        if (samples == null || samples.isEmpty()) {
            throw new IllegalArgumentException(
                    "Muestras inválidas: se requiere una serie no vacía de tamaños comparables");
        }

        Set<String> algorithmIds = new LinkedHashSet<>();
        Set<Integer> positiveSizes = new LinkedHashSet<>();
        for (int index = 0; index < samples.size(); index++) {
            AlgorithmSample sample = samples.get(index);
            if (sample == null) {
                throw new IllegalArgumentException(
                        "Muestra inválida en posición " + index + ": la referencia es nula");
            }
            int inputSize = sample.inputSize();
            if (inputSize < 0) {
                throw new IllegalArgumentException(
                        "Muestra inválida en posición " + index
                                + ": el tamaño de entrada no puede ser negativo (" + inputSize + ")");
            }
            String sampleAlgorithmId = sample.algorithmId();
            if (sampleAlgorithmId == null || sampleAlgorithmId.isBlank()) {
                throw new IllegalArgumentException(
                        "Muestra inválida en posición " + index
                                + ": algorithmId no puede ser nulo ni vacío");
            }
            algorithmIds.add(sampleAlgorithmId);
            if (inputSize > 0) {
                positiveSizes.add(inputSize);
            }
        }

        if (algorithmIds.size() > 1) {
            throw new IllegalArgumentException(
                    "Muestras no homogéneas: se mezclan los algoritmos " + algorithmIds);
        }
        if (positiveSizes.size() < 2) {
            throw new IllegalArgumentException(
                    "Tamaños de entrada no comparables: se requieren al menos dos tamaños "
                            + "positivos distintos y se recibieron " + positiveSizes);
        }

        List<AlgorithmSample> ordered = new ArrayList<>(samples);
        ordered.sort(Comparator.comparingInt(AlgorithmSample::inputSize));
        return ordered;
    }

    private AlgorithmMetrics measureSample(
            AlgorithmSample sample, BaselineAlgorithm baseline, String algorithmId) {
        long memoryBefore = memoryReading.read();
        long startedAt = clockReading.read();
        BaselineExecution execution = executeBaseline(baseline, sample);
        long elapsedNanos = Math.max(0L, clockReading.read() - startedAt);
        long memoryDelta = memoryReading.read() - memoryBefore;

        return new AlgorithmMetrics(
                algorithmId,
                sample.inputSize(),
                execution.comparisonCount(),
                elapsedNanos,
                memoryDelta);
    }

    private static String estimateComplexity(List<AlgorithmMetrics> metrics) {
        List<AlgorithmMetrics> usable = new ArrayList<>();
        for (AlgorithmMetrics metric : metrics) {
            if (metric.inputSize() > 0) {
                usable.add(metric);
            }
        }
        usable.sort(Comparator.comparingInt(AlgorithmMetrics::inputSize));

        List<Double> exponents = new ArrayList<>();
        for (int index = 1; index < usable.size(); index++) {
            AlgorithmMetrics previous = usable.get(index - 1);
            AlgorithmMetrics current = usable.get(index);
            if (current.inputSize() <= previous.inputSize()) {
                continue;
            }
            if (previous.comparisonCount() <= 0L || current.comparisonCount() <= 0L) {
                continue;
            }
            double sizeRatio = (double) current.inputSize() / previous.inputSize();
            double workRatio = (double) current.comparisonCount() / previous.comparisonCount();
            if (sizeRatio <= 1.0d || workRatio <= 0.0d) {
                continue;
            }
            double exponent = Math.log(workRatio) / Math.log(sizeRatio);
            if (!Double.isNaN(exponent) && !Double.isInfinite(exponent)) {
                exponents.add(exponent);
            }
        }

        if (exponents.isEmpty()) {
            return "indeterminada";
        }

        exponents.sort(Double::compareTo);
        double exponent = median(exponents);
        if (exponent < 0.5d) {
            return "O(1)";
        }
        if (exponent <= 1.35d) {
            return "O(n)";
        }
        if (exponent <= 1.75d) {
            return "O(n log n)";
        }
        if (exponent <= 2.4d) {
            return "O(n^2)";
        }
        if (exponent <= 3.4d) {
            return "O(n^3)";
        }
        return "O(n^" + Math.max(4L, Math.round(exponent)) + ")";
    }

    private static double median(List<Double> sortedValues) {
        int middle = sortedValues.size() / 2;
        if (sortedValues.size() % 2 == 1) {
            return sortedValues.get(middle);
        }
        return (sortedValues.get(middle - 1) + sortedValues.get(middle)) / 2.0d;
    }

    private static List<String> improvementAreas() {
        return List.of(
                "Pertenencia: para las consultas de pertenencia, reemplazar el recorrido "
                        + "lineal por un HashSet; contains pasa de O(n) a O(1) amortizado.",
                "Duplicados: para la detección de duplicados, sustituir la comparación par a "
                        + "par por una pasada con HashSet que ubique el primer repetido en O(n).",
                "Frecuencias: para el cálculo de frecuencias, acumular identificadores y "
                        + "conteos en un HashMap en una sola pasada O(n), evitando recuentos anidados.");
    }

    /*
     * Los puertos se invocan a través de un puente reflexivo pequeño y
     * contenido: la capa de aplicación no conoce la firma concreta publicada
     * por cada adaptador y las pruebas pueden inyectar dobles con costos
     * controlados sin acoplar el analizador a una implementación puntual.
     */
    private static BaselineExecution executeBaseline(
            BaselineAlgorithm baseline, AlgorithmSample sample) {
        Method method = findBaselineMethod(baseline, sample);
        if (method == null) {
            throw new IllegalStateException(
                    "El puerto BaselineAlgorithm no expone una operación de ejecución compatible");
        }
        Object result = invoke(baseline, method, baselineArguments(method, sample));
        return toBaselineExecution(result);
    }

    private static Method findBaselineMethod(BaselineAlgorithm baseline, AlgorithmSample sample) {
        Method selected = null;
        int bestScore = 0;
        for (Method method : baseline.getClass().getMethods()) {
            if (!isInstanceOperation(method) || method.getReturnType() == void.class) {
                continue;
            }
            if (method.getParameterCount() > 1) {
                continue;
            }

            int score = 0;
            int nameIndex = BASELINE_METHOD_NAMES.indexOf(
                    method.getName().toLowerCase(Locale.ROOT));
            if (nameIndex >= 0) {
                score += 10 - Math.min(nameIndex, 9);
            }

            Class<?> returnType = wrap(method.getReturnType());
            if (BaselineExecution.class.isAssignableFrom(returnType)) {
                score += 6;
            } else if (Number.class.isAssignableFrom(returnType)) {
                score += 3;
            } else if (returnType == Boolean.class) {
                score += 1;
            } else {
                score -= 2;
            }

            if (method.getParameterCount() == 0) {
                score -= 2;
            } else {
                Class<?> parameterType = method.getParameterTypes()[0];
                List<String> values = sample.values();
                if (parameterType.isInstance(sample)) {
                    score += 4;
                } else if (values != null && parameterType.isInstance(values)) {
                    score += 3;
                } else if (parameterType == Integer.class || parameterType == Long.class) {
                    score += 2;
                } else if (parameterType.isInstance(sample.algorithmId())) {
                    score += 1;
                } else {
                    score -= 6;
                }
            }

            if (method.getDeclaringClass().isInterface()) {
                score += 1;
            }
            if (score > bestScore) {
                bestScore = score;
                selected = method;
            }
        }
        return selected;
    }

    private static Object[] baselineArguments(Method method, AlgorithmSample sample) {
        if (method.getParameterCount() == 0) {
            return new Object[0];
        }
        Class<?> parameterType = method.getParameterTypes()[0];
        if (parameterType.isInstance(sample)) {
            return new Object[]{sample};
        }
        List<String> values = sample.values();
        if (values != null && parameterType.isInstance(values)) {
            return new Object[]{values};
        }
        if (parameterType == Integer.class) {
            return new Object[]{sample.inputSize()};
        }
        if (parameterType == Long.class) {
            return new Object[]{(long) sample.inputSize()};
        }
        String algorithmId = sample.algorithmId();
        if (algorithmId != null && parameterType.isInstance(algorithmId)) {
            return new Object[]{algorithmId};
        }
        throw new IllegalStateException(
                "No se pudo adaptar la muestra al parámetro " + parameterType.getName()
                        + " de la línea base");
    }

    private static BaselineExecution toBaselineExecution(Object result) {
        if (result == null) {
            return new BaselineExecution(0L, false);
        }
        if (result instanceof BaselineExecution execution) {
            return execution;
        }
        if (result instanceof Number number) {
            return new BaselineExecution(Math.max(0L, number.longValue()), false);
        }
        if (result instanceof Boolean duplicateFound) {
            return new BaselineExecution(duplicateFound ? 1L : 0L, duplicateFound);
        }
        long comparisons = readLongAccessor(result,
                List.of("comparisonCount", "operationCount", "comparisons", "comparisonCountTotal"));
        boolean duplicateFound = readBooleanAccessor(result,
                List.of("duplicateFound", "isDuplicateFound", "hasDuplicate"));
        return new BaselineExecution(Math.max(0L, comparisons), duplicateFound);
    }

    private static long readLongAccessor(Object target, List<String> accessorNames) {
        for (String accessorName : accessorNames) {
            Method method = findAccessor(target.getClass(), accessorName, false);
            if (method != null) {
                Object value = invoke(target, method, new Object[0]);
                if (value instanceof Number number) {
                    return number.longValue();
                }
            }
        }
        return 0L;
    }

    private static boolean readBooleanAccessor(Object target, List<String> accessorNames) {
        for (String accessorName : accessorNames) {
            Method method = findAccessor(target.getClass(), accessorName, true);
            if (method != null) {
                Object value = invoke(target, method, new Object[0]);
                if (value instanceof Boolean booleanValue) {
                    return booleanValue;
                }
            }
        }
        return false;
    }

    private static Method findAccessor(Class<?> type, String name, boolean booleanAccessor) {
        for (Method method : type.getMethods()) {
            if (!isInstanceOperation(method) || method.getParameterCount() != 0) {
                continue;
            }
            if (!method.getName().equalsIgnoreCase(name)) {
                continue;
            }
            Class<?> returnType = wrap(method.getReturnType());
            boolean compatible = booleanAccessor
                    ? returnType == Boolean.class
                    : Number.class.isAssignableFrom(returnType);
            if (compatible) {
                return method;
            }
        }
        return null;
    }

    private static LongReading buildClockReading(ExecutionClock executionClock) {
        if (executionClock == null) {
            return System::nanoTime;
        }
        Method method = findReadingMethod(executionClock.getClass(), CLOCK_METHOD_NAMES, true);
        if (method == null) {
            return System::nanoTime;
        }
        if (wrap(method.getReturnType()) == Instant.class) {
            return () -> {
                Object value = invoke(executionClock, method, new Object[0]);
                if (value instanceof Instant instant) {
                    return instant.getEpochSecond() * 1_000_000_000L + instant.getNano();
                }
                return System.nanoTime();
            };
        }
        long scale = method.getName().toLowerCase(Locale.ROOT).contains("milli")
                ? 1_000_000L
                : 1L;
        return () -> {
            Object value = invoke(executionClock, method, new Object[0]);
            return value instanceof Number number
                    ? number.longValue() * scale
                    : System.nanoTime();
        };
    }

    private static LongReading buildMemoryReading(MemoryMeter memoryMeter) {
        if (memoryMeter == null) {
            return BaselineAlgorithmAnalyzer::usedMemoryFromRuntime;
        }
        Method method = findReadingMethod(memoryMeter.getClass(), MEMORY_METHOD_NAMES, false);
        if (method == null) {
            return BaselineAlgorithmAnalyzer::usedMemoryFromRuntime;
        }
        return () -> {
            Object value = invoke(memoryMeter, method, new Object[0]);
            return value instanceof Number number
                    ? number.longValue()
                    : usedMemoryFromRuntime();
        };
    }

    private static Method findReadingMethod(
            Class<?> type, List<String> preferredNames, boolean allowInstant) {
        List<Method> candidates = List.of(type.getMethods());
        for (String preferredName : preferredNames) {
            for (Method method : candidates) {
                if (method.getName().equalsIgnoreCase(preferredName)
                        && isCompatibleReading(method, allowInstant)) {
                    return method;
                }
            }
        }
        for (Method method : candidates) {
            if (isCompatibleReading(method, allowInstant)) {
                return method;
            }
        }
        return null;
    }

    private static boolean isCompatibleReading(Method method, boolean allowInstant) {
        if (!isInstanceOperation(method)
                || method.getParameterCount() != 0
                || method.getReturnType() == void.class) {
            return false;
        }
        Class<?> returnType = wrap(method.getReturnType());
        return Number.class.isAssignableFrom(returnType)
                || (allowInstant && returnType == Instant.class);
    }

    private static boolean isInstanceOperation(Method method) {
        return method.getDeclaringClass() != Object.class
                && !method.isSynthetic()
                && !method.isBridge()
                && !Modifier.isStatic(method.getModifiers());
    }

    private static Object invoke(Object target, Method method, Object[] arguments) {
        try {
            if (!method.canAccess(target)) {
                method.setAccessible(true);
            }
            return method.invoke(target, arguments);
        } catch (IllegalAccessException | SecurityException exception) {
            throw new IllegalStateException(
                    "No se pudo acceder a la operación " + method.getName()
                            + " del colaborador " + target.getClass().getSimpleName(),
                    exception);
        } catch (InvocationTargetException exception) {
            Throwable cause = exception.getCause();
            if (cause instanceof RuntimeException runtimeException) {
                throw runtimeException;
            }
            if (cause instanceof Error error) {
                throw error;
            }
            throw new IllegalStateException(
                    "El colaborador " + target.getClass().getSimpleName()
                            + " falló al ejecutar " + method.getName(),
                    cause);
        }
    }

    private static long usedMemoryFromRuntime() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory();
    }

    private static Class<?> wrap(Class<?> type) {
        if (!type.isPrimitive()) {
            return type;
        }
        if (type == long.class) {
            return Long.class;
        }
        if (type == int.class) {
            return Integer.class;
        }
        if (type == boolean.class) {
            return Boolean.class;
        }
        if (type == double.class) {
            return Double.class;
        }
        if (type == float.class) {
            return Float.class;
        }
        if (type == short.class) {
            return Short.class;
        }
        if (type == byte.class) {
            return Byte.class;
        }
        if (type == char.class) {
            return Character.class;
        }
        return type;
    }

    @FunctionalInterface
    private interface LongReading {
        long read();
    }
}

// === ARCHIVO: src/main/java/com/pragma/algorithms/application/optimization/SetDuplicateDetector.java ===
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

// === ARCHIVO: src/main/java/com/pragma/algorithms/application/optimization/MapFrequencyAnalyzer.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.pragma.algorithms.application.optimization;

import com.pragma.algorithms.domain.model.FrequencyReport;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.RecordComponent;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/**
 * Construye las frecuencias de una muestra en una sola pasada con
 * {@link HashMap} y determina la moda sin ordenar la entrada.
 *
 * <p>El conteo de operaciones registra los elementos procesados. Cuando dos o
 * más valores comparten la frecuencia máxima se conserva el menor valor, por
 * lo que el resultado es determinista incluso si cambia el orden de inserción
 * del mapa.</p>
 */
public final class MapFrequencyAnalyzer {

    private static final String ALGORITHM_ID = "map-frequency-analyzer";

    /**
     * Calcula todas las frecuencias y la moda de la muestra.
     *
     * @param values valores a procesar
     * @return informe con frecuencias, moda opcional y trabajo realizado
     * @throws IllegalArgumentException si {@code values} o alguno de sus elementos es nulo
     */
    public FrequencyReport analyze(List<Integer> values) {
      throw new UnsupportedOperationException("TODO(reto): analyze");
    }

    private FrequencyReport buildReport(
            Map<Integer, Integer> frequencies,
            Optional<Integer> mode,
            long operationCount,
            int inputSize) {
              throw new UnsupportedOperationException("TODO(reto): buildReport");
            }

    private Object argumentFor(
            RecordComponent component,
            Map<Integer, Integer> frequencies,
            Optional<Integer> mode,
            long operationCount,
            int inputSize) {
              throw new UnsupportedOperationException("TODO(reto): argumentFor");
            }

    private Map<Object, Object> adaptFrequencies(
            Map<Integer, Integer> frequencies, Type mapType) {
              throw new UnsupportedOperationException("TODO(reto): adaptFrequencies");
            }

    private Optional<Object> adaptMode(Optional<Integer> mode, Type optionalType) {
      throw new UnsupportedOperationException("TODO(reto): adaptMode");
    }

    private Type typeArgument(Type type, int index) {
      throw new UnsupportedOperationException("TODO(reto): typeArgument");
    }

    private Object convertNumber(Number value, Type targetType) {
      throw new UnsupportedOperationException("TODO(reto): convertNumber");
    }

    private Class<?> rawClass(Type type) {
      throw new UnsupportedOperationException("TODO(reto): rawClass");
    }
}

// === ARCHIVO: src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java ===
package com.pragma.algorithms.application.evaluation;

import com.pragma.algorithms.domain.model.AlgorithmMetrics;
import com.pragma.algorithms.domain.model.AnalysisReport;
import com.pragma.algorithms.domain.model.EvaluationReport;
import com.pragma.algorithms.domain.model.MetricComparison;
import com.pragma.algorithms.domain.model.OptimizationThresholds;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.RecordComponent;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Compara las mediciones de una implementación base con las de su versión
 * optimizada, manteniendo visibles las regresiones por tamaño de entrada.
 */
public final class OptimizationImpactEvaluator {

    private static final double EPSILON = 1.0e-9d;
    private static final double LARGE_FINITE_VALUE = 1.0e12d;
    private static final Object UNSUPPORTED_VALUE = new Object();

    /**
     * Evalúa el impacto de la optimización sobre exactamente los mismos
     * tamaños de entrada. Las repeticiones de cada tamaño se agregan por
     * promedio y su variabilidad se conserva como criterio de confianza.
     *
     * @param baseline informe de la implementación de referencia
     * @param optimized informe de la implementación optimizada
     * @param thresholds umbrales de aceptación y calidad de medición
     * @return informe con comparaciones, resultado, límites y recomendaciones
     */
    public EvaluationReport evaluate(
            AnalysisReport baseline,
            AnalysisReport optimized,
            OptimizationThresholds thresholds) {
        if (baseline == null) {
            throw new IllegalArgumentException("baseline no puede ser nulo");
        }
        if (optimized == null) {
            throw new IllegalArgumentException("optimized no puede ser nulo");
        }
        if (thresholds == null) {
            throw new IllegalArgumentException("thresholds no puede ser nulo");
        }

        ThresholdPolicy policy = ThresholdPolicy.from(thresholds);
        Map<Integer, List<AlgorithmMetrics>> baselineBySize = groupByInputSize(baseline.metrics());
        Map<Integer, List<AlgorithmMetrics>> optimizedBySize = groupByInputSize(optimized.metrics());
        validateComparableReports(baselineBySize, optimizedBySize);

        List<ComparisonDraft> drafts = new ArrayList<>();
        List<MetricComparison> comparisons = new ArrayList<>();
        for (Integer inputSize : baselineBySize.keySet()) {
            Stats baselineStats = Stats.from(baselineBySize.get(inputSize));
            Stats optimizedStats = Stats.from(optimizedBySize.get(inputSize));
            ComparisonDraft draft = buildDraft(inputSize, baselineStats, optimizedStats, policy);
            drafts.add(draft);
            comparisons.add(createMetricComparison(draft, policy));
        }

        boolean regressionDetected = drafts.stream().anyMatch(ComparisonDraft::regression);
        boolean inconclusive = drafts.stream().anyMatch(
                draft -> draft.insufficientRepetitions() || draft.excessiveVariability());
        double averageSpeedup = drafts.stream()
                .mapToDouble(ComparisonDraft::speedup)
                .average()
                .orElse(0.0d);
        double averageReduction = drafts.stream()
                .mapToDouble(ComparisonDraft::operationReductionPercent)
                .average()
                .orElse(0.0d);
        boolean memoryWithinThresholds = drafts.stream()
                .allMatch(draft -> policy.memoryWithin(
                        draft.baseline().meanMemoryBytes(),
                        draft.optimized().meanMemoryBytes(),
                        draft.memoryDeltaBytes(),
                        draft.memoryIncreasePercent()));
        boolean thresholdsMet = !inconclusive
                && !regressionDetected
                && memoryWithinThresholds
                && averageSpeedup + EPSILON >= policy.minSpeedup
                && averageReduction + EPSILON >= policy.minOperationReductionPercent;

        Outcome outcome = resolveOutcome(inconclusive, regressionDetected, thresholdsMet);
        List<Integer> regressedSizes = drafts.stream()
                .filter(ComparisonDraft::regression)
                .map(ComparisonDraft::inputSize)
                .toList();
        boolean largestRegression = drafts.get(drafts.size() - 1).regression();
        List<String> limitations = buildLimitations(drafts, policy);
        List<String> recommendations = buildRecommendations(
                outcome, regressedSizes, inconclusive, largestRegression);
        String summary = buildSummary(outcome, thresholdsMet);

        EvaluationDraft reportDraft = new EvaluationDraft(
                buildReportId(baseline, optimized),
                baseline.algorithmId(),
                Instant.now(),
                baseline,
                optimized,
                thresholds,
                comparisons,
                List.copyOf(baselineBySize.keySet()),
                regressedSizes,
                limitations,
                recommendations,
                summary,
                outcome,
                thresholdsMet,
                regressionDetected,
                inconclusive,
                averageSpeedup,
                averageReduction,
                drafts.stream().mapToDouble(ComparisonDraft::memoryDeltaBytes).average().orElse(0.0d),
                baselineBySize.lastKey(),
                largestRegression,
                baseline.totalComparisons(),
                optimized.totalComparisons());
        return createEvaluationReport(reportDraft);
    }

    private static Map<Integer, List<AlgorithmMetrics>> groupByInputSize(List<AlgorithmMetrics> metrics) {
        Map<Integer, List<AlgorithmMetrics>> grouped = new TreeMap<>();
        for (AlgorithmMetrics metric : metrics) {
            grouped.computeIfAbsent(metric.inputSize(), ignored -> new ArrayList<>()).add(metric);
        }
        return grouped;
    }

    private static void validateComparableReports(
            Map<Integer, List<AlgorithmMetrics>> baseline,
            Map<Integer, List<AlgorithmMetrics>> optimized) {
        if (baseline.isEmpty() || optimized.isEmpty()) {
            throw new IllegalArgumentException(
                    "Los reportes no son comparables: ambos deben contener métricas por tamaño de entrada");
        }
        if (!baseline.keySet().equals(optimized.keySet())) {
            Set<Integer> missingInOptimized = new TreeSet<>(baseline.keySet());
            missingInOptimized.removeAll(optimized.keySet());
            Set<Integer> missingInBaseline = new TreeSet<>(optimized.keySet());
            missingInBaseline.removeAll(baseline.keySet());
            throw new IllegalArgumentException(
                    "Los reportes no son comparables por tamaños de entrada; faltan en optimized="
                            + missingInOptimized + ", faltan en baseline=" + missingInBaseline);
        }
    }

    private static ComparisonDraft buildDraft(
            int inputSize,
            Stats baseline,
            Stats optimized,
            ThresholdPolicy policy) {
        double speedup = resolveSpeedup(baseline, optimized);
        double reductionFactor = operationReductionFactor(
                baseline.meanOperations(), optimized.meanOperations());
        double reductionPercent = operationReductionPercent(
                baseline.meanOperations(), optimized.meanOperations());
        double memoryDelta = optimized.meanMemoryBytes() - baseline.meanMemoryBytes();
        double memoryIncreasePercent = memoryIncreasePercent(
                baseline.meanMemoryBytes(), optimized.meanMemoryBytes());

        boolean timeRegression;
        if (baseline.meanElapsedNanos() > EPSILON || optimized.meanElapsedNanos() > EPSILON) {
            timeRegression = optimized.meanElapsedNanos() > baseline.meanElapsedNanos() + EPSILON;
        } else {
            timeRegression = optimized.meanOperations() > baseline.meanOperations() + EPSILON;
        }
        boolean memoryRegression = !policy.memoryWithin(
                baseline.meanMemoryBytes(),
                optimized.meanMemoryBytes(),
                memoryDelta,
                memoryIncreasePercent);
        boolean insufficientRepetitions = baseline.repetitions() < policy.minRepetitions
                || optimized.repetitions() < policy.minRepetitions;
        boolean excessiveVariability = exceedsVariability(baseline, policy)
                || exceedsVariability(optimized, policy);
        boolean regression = timeRegression || memoryRegression;
        boolean withinThresholds = !regression
                && !insufficientRepetitions
                && !excessiveVariability
                && speedup + EPSILON >= policy.minSpeedup
                && reductionPercent + EPSILON >= policy.minOperationReductionPercent;

        return new ComparisonDraft(
                inputSize,
                baseline,
                optimized,
                speedup,
                reductionFactor,
                reductionPercent,
                memoryDelta,
                memoryIncreasePercent,
                timeRegression,
                memoryRegression,
                regression,
                insufficientRepetitions,
                excessiveVariability,
                withinThresholds);
    }

    private static double resolveSpeedup(Stats baseline, Stats optimized) {
        if (baseline.meanElapsedNanos() > EPSILON || optimized.meanElapsedNanos() > EPSILON) {
            return ratio(baseline.meanElapsedNanos(), optimized.meanElapsedNanos());
        }
        return operationReductionFactor(baseline.meanOperations(), optimized.meanOperations());
    }

    private static boolean exceedsVariability(Stats stats, ThresholdPolicy policy) {
        if (stats.repetitions() < 2) {
            return false;
        }
        double observed = policy.variabilityAsPercent
                ? stats.coefficientOfVariation() * 100.0d
                : stats.coefficientOfVariation();
        return observed > policy.maxVariability + EPSILON;
    }

    private static double ratio(double numerator, double denominator) {
        if (denominator > EPSILON) {
            return Math.min(numerator / denominator, LARGE_FINITE_VALUE);
        }
        if (Math.abs(numerator) <= EPSILON) {
            return 1.0d;
        }
        return LARGE_FINITE_VALUE;
    }

    private static double operationReductionFactor(double baselineOperations, double optimizedOperations) {
        if (baselineOperations <= EPSILON) {
            return optimizedOperations <= EPSILON ? 1.0d : 0.0d;
        }
        if (optimizedOperations <= EPSILON) {
            return LARGE_FINITE_VALUE;
        }
        return baselineOperations / optimizedOperations;
    }

    private static double operationReductionPercent(double baselineOperations, double optimizedOperations) {
        if (baselineOperations <= EPSILON) {
            return optimizedOperations <= EPSILON ? 0.0d : -100.0d;
        }
        return (baselineOperations - optimizedOperations) * 100.0d / baselineOperations;
    }

    private static double memoryIncreasePercent(double baselineMemory, double optimizedMemory) {
        double delta = optimizedMemory - baselineMemory;
        if (Math.abs(baselineMemory) <= EPSILON) {
            if (Math.abs(delta) <= EPSILON) {
                return 0.0d;
            }
            return delta > 0.0d ? LARGE_FINITE_VALUE : -100.0d;
        }
        return delta * 100.0d / Math.abs(baselineMemory);
    }

    private static Outcome resolveOutcome(
            boolean inconclusive,
            boolean regressionDetected,
            boolean thresholdsMet) {
        if (inconclusive) {
            return Outcome.INCONCLUSIVE;
        }
        if (regressionDetected) {
            return Outcome.REGRESSION;
        }
        if (thresholdsMet) {
            return Outcome.IMPROVEMENT;
        }
        return Outcome.BELOW_THRESHOLDS;
    }

    private static List<String> buildLimitations(List<ComparisonDraft> drafts, ThresholdPolicy policy) {
        List<String> limitations = new ArrayList<>();
        limitations.add(
                \"El speedup se calcula con promedios de elapsedNanos y no garantiza el mismo resultado bajo carga concurrente.\");
        limitations.add(
                \"El delta de memoria es una aproximación basada en las lecturas disponibles y puede incluir ruido del recolector.\");
        for (ComparisonDraft draft : drafts) {
            if (draft.insufficientRepetitions()) {
                limitations.add(\"El tamaño \" + draft.inputSize()
                        + \" no alcanza las repeticiones mínimas configuradas (\"
                        + policy.minRepetitions + \").\");
            }\n            if (draft.excessiveVariability()) {\n                limitations.add(\"La variabilidad de las mediciones del tamaño \" + draft.inputSize()\n                        + \" supera el límite configurado; la diferencia no es concluyente.\");\n            }\n        }\n        return List.copyOf(limitations);\n    }\n\n    private static List<String> buildRecommendations(\n            Outcome outcome,\n            List<Integer> regressedSizes,\n            boolean inconclusive,\n            boolean largestRegression) {\n        List<String> recommendations = new ArrayList<>();\n        if (!regressedSizes.isEmpty()) {\n            recommendations.add(\n                    \"Se recomienda una optimización adicional para los tamaños \" + regressedSizes\n                            + \" antes de promover la versión optimizada.\");\n        }\n        if (largestRegression) {\n            recommendations.add(\n                    \"Revisar asignaciones, copias defensivas y estructuras auxiliares en el mayor tamaño de entrada.\");\n        }\n        if (inconclusive) {\n            recommendations.add(\n                    \"Aumentar las repeticiones y estabilizar el entorno antes de afirmar una mejora sustentada.\");\n        }\n        if (outcome == Outcome.BELOW_THRESHOLDS) {\n            recommendations.add(\n                    \"Ajustar la implementación o renegociar los umbrales con evidencia de los tamaños evaluados.\");\n        }\n        if (outcome == Outcome.IMPROVEMENT) {\n            recommendations.add(\n                    \"Conservar la implementación optimizada y monitorear los mismos tamaños en cada regresión de rendimiento.\");\n        }\n        return List.copyOf(recommendations);\n    }\n\n    private static String buildSummary(Outcome outcome, boolean thresholdsMet) {\n        return switch (outcome) {\n            case IMPROVEMENT -> thresholdsMet\n                    ? \"La optimización cumple los umbrales y no presenta regresiones en los tamaños evaluados.\"\n                    : \"La optimización muestra una mejora que requiere revisión de umbrales.\";\n            case REGRESSION -> \"Se detectaron regresiones por tamaño; el promedio agregado no las oculta.\";\n            case INCONCLUSIVE -> \"Las mediciones no son concluyentes por repeticiones o variabilidad insuficientes.\";\n            case BELOW_THRESHOLDS -> \"No hay regresión, pero la mejora no alcanza los umbrales configurados.\";\n        };\n    }\n\n    private static String buildReportId(AnalysisReport baseline, AnalysisReport optimized) {\n        return \"evaluation-\" + baseline.reportId() + \"-\" + optimized.reportId();\n    }\n\n    private static MetricComparison createMetricComparison(\n            ComparisonDraft draft,\n            ThresholdPolicy policy) {\n        AlgorithmMetrics baselineMetric = aggregateMetric(\n                \"baseline-\" + draft.inputSize(),\n                draft.inputSize(),\n                draft.baseline());\n        AlgorithmMetrics optimizedMetric = aggregateMetric(\n                \"optimized-\" + draft.inputSize(),\n                draft.inputSize(),\n                draft.optimized());\n        return constructRecord(\n                MetricComparison.class,\n                component -> metricComponentValues(\n                        component, draft, policy, baselineMetric, optimizedMetric));\n    }\n\n    private static AlgorithmMetrics aggregateMetric(String algorithmId, int inputSize, Stats stats) {\n        return new AlgorithmMetrics(\n                algorithmId,\n                inputSize,\n                Math.max(0L, Math.round(stats.meanOperations())),\n                Math.max(0L, Math.round(stats.meanElapsedNanos())),\n                Math.round(stats.meanMemoryBytes()));\n    }\n\n    private static List<Object> metricComponentValues(\n            RecordComponent component,\n            ComparisonDraft draft,\n            ThresholdPolicy policy,\n            AlgorithmMetrics baselineMetric,\n            AlgorithmMetrics optimizedMetric) {\n        String name = normalize(component.getName());\n        Class<?> type = component.getType();\n\n        if (name.contains(\"inputsize\") || name.equals(\"size\") || name.equals(\"n\")) {\n            return values(draft.inputSize());\n        }\n        if (type == AlgorithmMetrics.class) {\n            return values(name.contains(\"optimized\") || name.contains(\"optimised\")\n                    ? optimizedMetric\n                    : baselineMetric);\n        }\n        if (isList(type) && genericTypeContains(component, \"AlgorithmMetrics\")) {\n            return values(name.contains(\"optimized\") || name.contains(\"optimised\")\n                    ? List.of(optimizedMetric)\n                    : List.of(baselineMetric));\n        }\n        if (name.contains(\"speedup\") || name.contains(\"acceleration\") || name.equals(\"timefactor\")) {\n            return values(draft.speedup());\n        }\n        if (name.contains(\"reduction\") || name.contains(\"reduced\")) {\n            return reductionValues(name, type, draft, policy);\n        }\n        if (name.contains(\"memory\") || name.contains(\"heap\")) {\n            if (name.contains(\"baseline\")) {\n                return values(draft.baseline().meanMemoryBytes());\n            }\n            if (name.contains(\"optimized\") || name.contains(\"optimised\")) {\n                return values(draft.optimized().meanMemoryBytes());\n            }\n            if (name.contains(\"percent\") || name.contains(\"percentage\")) {\n                return values(draft.memoryIncreasePercent());\n            }\n            if (name.contains(\"ratio\") || name.contains(\"factor\")) {\n                return values(draft.memoryIncreasePercent() / 100.0d);\n            }\n            return values(draft.memoryDeltaBytes());\n        }\n        if (name.contains(\"regression\") || name.contains(\"degradation\")) {\n            if (isBoolean(type)) {\n                return values(draft.regression());\n            }\n            return values(draft.regression() ? 1 : 0);\n        }\n        if (name.contains(\"within\") || name.contains(\"threshold\")\n                || name.contains(\"acceptable\") || name.contains(\"compliant\")) {\n            return values(draft.withinThresholds());\n        }\n        if (name.contains(\"elapsed\") || name.contains(\"duration\")\n                || name.contains(\"time\") || name.contains(\"nanos\")) {\n            if (name.contains(\"baseline\")) {\n                return values(draft.baseline().meanElapsedNanos());\n            }\n            if (name.contains(\"optimized\") || name.contains(\"optimised\")) {\n                return values(draft.optimized().meanElapsedNanos());\n            }\n            return values(draft.optimized().meanElapsedNanos());\n        }\n        if (name.contains(\"operation\") || name.contains(\"comparison\") || name.contains(\"work\")) {\n            if (name.contains(\"baseline\")) {\n                return values(draft.baseline().meanOperations());\n            }\n            if (name.contains(\"optimized\") || name.contains(\"optimised\")) {\n                return values(draft.optimized().meanOperations());\n            }\n            return values(draft.optimized().meanOperations());\n        }\n        if (name.contains(\"repetition\") || name.contains(\"sample\") || name.contains(\"run\")) {\n            return values(Math.min(\n                    draft.baseline().repetitions(), draft.optimized().repetitions()));\n        }\n        if (name.contains(\"variability\") || name.contains(\"coefficient\") || name.contains(\"cv\")) {\n            return values(Math.max(\n                    draft.baseline().coefficientOfVariation(),\n                    draft.optimized().coefficientOfVariation()));\n        }\n        if (isBoolean(type) && (name.contains(\"time\") || name.contains(\"slower\"))) {\n            return values(draft.timeRegression());\n        }\n        if (isString(type) && (name.contains(\"summary\") || name.contains(\"conclusion\"))) {\n            return values(draft.regression()\n                    ? \"Regresión detectada para el tamaño \" + draft.inputSize()\n                    : \"Sin regresión para el tamaño \" + draft.inputSize());\n        }\n        return fallbackValues(component, baselineMetric, optimizedMetric);\n    }\n\n    private static List<Object> reductionValues(\n            String name,\n            Class<?> type,\n            ComparisonDraft draft,\n            ThresholdPolicy policy) {\n        if (name.contains(\"factor\")) {\n            return values(draft.operationReductionFactor());\n        }\n        if (name.contains(\"percent\") || name.contains(\"percentage\")) {\n            return values(draft.operationReductionPercent());\n        }\n        if (name.contains(\"ratio\")) {\n            return values(draft.operationReductionPercent() / 100.0d);\n        }\n        if (isIntegral(type)) {\n            return values(draft.operationReductionPercent(), draft.operationReductionFactor());\n        }\n        if (policy.reductionAsFraction) {\n            return values(\n                    draft.operationReductionPercent() / 100.0d,\n                    draft.operationReductionPercent(),\n                    draft.operationReductionFactor());\n        }\n        return values(\n                draft.operationReductionPercent(),\n                draft.operationReductionPercent() / 100.0d,\n                draft.operationReductionFactor());\n    }\n\n    private static EvaluationReport createEvaluationReport(EvaluationDraft draft) {\n        return constructRecord(\n                EvaluationReport.class,\n                component -> reportComponentValues(component, draft));\n    }\n\n    private static List<Object> reportComponentValues(\n            RecordComponent component,\n            EvaluationDraft draft) {\n        String name = normalize(component.getName());\n        Class<?> type = component.getType();\n\n        if (type == AnalysisReport.class) {\n            return values(name.contains(\"optimized\") ? draft.optimized() : draft.baseline());\n        }\n        if (type == OptimizationThresholds.class) {\n            return values(draft.thresholds());\n        }\n        if (isList(type)) {\n            if (genericTypeContains(component, \"MetricComparison\")) {\n                return values(draft.comparisons());\n            }\n            if (genericTypeContains(component, \"Integer\")) {\n                return values(name.contains(\"regress\")\n                        ? draft.regressedInputSizes()\n                        : draft.inputSizes());\n            }\n            if (genericTypeContains(component, \"String\")) {\n                if (name.contains(\"recommend\") || name.contains(\"action\") || name.contains(\"next\")) {\n                    return values(draft.recommendations());\n                }\n                if (name.contains(\"limit\") || name.contains(\"caveat\") || name.contains(\"restriction\")) {\n                    return values(draft.limitations());\n                }\n                return values(draft.limitations());\n            }\n        }\n        if (name.contains(\"reportid\") || name.equals(\"id\")) {\n            if (name.contains(\"baseline\")) {\n                return values(draft.baseline().reportId());\n            }\n            if (name.contains(\"optimized\")) {\n                return values(draft.optimized().reportId());\n            }\n            return values(draft.reportId());\n        }\n        if (name.contains(\"algorithmid\")) {\n            return values(name.contains(\"optimized\")\n                    ? draft.optimized().algorithmId()\n                    : draft.algorithmId());\n        }\n        if (name.contains(\"generatedat\") || name.contains(\"evaluatedat\")\n                || name.contains(\"createdat\") || name.equals(\"timestamp\")) {\n            return values(draft.generatedAt());\n        }\n        if (name.contains(\"outcome\") || name.equals(\"status\")\n                || name.equals(\"result\") || name.equals(\"verdict\")\n                || name.equals(\"evaluationresult\")) {\n            return outcomeValues(type, draft.outcome());\n        }\n        if (name.contains(\"summary\") || name.contains(\"conclusion\") || name.equals(\"message\")) {\n            return values(draft.summary());\n        }\n        if (name.contains(\"regression\")) {\n            if (name.contains(\"largest\") || name.contains(\"max\")) {\n                return values(draft.largestRegression());\n            }\n            if (isBoolean(type)) {\n                return values(draft.regressionDetected());\n            }\n            return values(draft.regressedInputSizes().size());\n        }\n        if (name.contains(\"inconclusive\") || name.contains(\"conclusive\")) {\n            return values(name.contains(\"inconclusive\")\n                    ? draft.inconclusive()\n                    : !draft.inconclusive());\n        }\n        if (name.contains(\"threshold\") || name.contains(\"acceptable\")\n                || name.contains(\"accepted\") || name.contains(\"success\")) {\n            if (isBoolean(type)) {\n                return values(draft.thresholdsMet());\n            }\n        }\n        if (name.contains(\"improvement\") || name.contains(\"improved\")) {\n            return values(draft.outcome() == Outcome.IMPROVEMENT && draft.thresholdsMet());\n        }\n        if (name.contains(\"speedup\")) {\n            return values(draft.averageSpeedup());\n        }\n        if (name.contains(\"reduction\")) {\n            if (name.contains(\"percent\") || name.contains(\"percentage\")) {\n                return values(draft.averageOperationReductionPercent());\n            }\n            if (name.contains(\"factor\") || name.contains(\"ratio\")) {\n                return values(draft.averageOperationReductionPercent() / 100.0d);\n            }\n            return values(draft.averageOperationReductionPercent());\n        }\n        if (name.contains(\"memory\")) {\n            return values(draft.averageMemoryDelta());\n        }\n        if (name.contains(\"baseline\") && (name.contains(\"operation\") || name.contains(\"comparison\"))) {\n            return values(draft.totalBaselineOperations());\n        }\n        if (name.contains(\"optimized\") && (name.contains(\"operation\") || name.contains(\"comparison\"))) {\n            return values(draft.totalOptimizedOperations());\n        }\n        if (name.contains(\"largest\") && name.contains(\"input\")) {\n            return values(draft.largestInputSize());\n        }\n        if (name.contains(\"comparison\") && isIntegral(type)) {\n            return values(draft.comparisons().size());\n        }\n        if (name.contains(\"limitation\") || name.contains(\"limits\")) {\n            return values(draft.limitations());\n        }\n        if (name.contains(\"recommendation\")) {\n            return values(draft.recommendations());\n        }\n        return fallbackValues(\n                component,\n                draft.baseline(),\n                draft.optimized(),\n                draft.thresholds(),\n                draft.comparisons(),\n                draft.limitations(),\n                draft.recommendations());\n    }\n\n    private static List<Object> outcomeValues(Class<?> targetType, Outcome outcome) {\n        List<String> candidates = switch (outcome) {\n            case IMPROVEMENT -> List.of(\n                    \"IMPROVEMENT\", \"IMPROVED\", \"ACCEPTABLE_IMPROVEMENT\", \"MEETS_THRESHOLDS\",\n                    \"ACCEPTABLE\", \"APPROVED\", \"SUCCESS\", \"OPTIMIZED\");\n            case REGRESSION -> List.of(\n                    \"REGRESSION\", \"REGRESSED\", \"PERFORMANCE_REGRESSION\", \"DEGRADATION\",\n                    \"REJECTED\", \"UNACCEPTABLE\");\n            case INCONCLUSIVE -> List.of(\n                    \"INCONCLUSIVE\", \"INCONCLUSIVE_RESULT\", \"NOT_CONCLUSIVE\",\n                    \"UNDETERMINED\", \"UNKNOWN\");\n            case BELOW_THRESHOLDS -> List.of(\n                    \"BELOW_THRESHOLDS\", \"THRESHOLDS_NOT_MET\", \"NOT_MET\", \"NO_IMPROVEMENT\",\n                    \"UNCHANGED\", \"INCONCLUSIVE\");\n        };\n        if (!targetType.isEnum()) {\n            return new ArrayList<>(candidates);\n        }\n        List<Object> enumValues = new ArrayList<>();\n        Object[] constants = targetType.getEnumConstants();\n        for (String candidate : candidates) {\n            for (Object constant : constants) {\n                if (((Enum<?>) constant).name().equalsIgnoreCase(candidate)\n                        || normalize(((Enum<?>) constant).name()).equals(normalize(candidate))) {\n                    if (!enumValues.contains(constant)) {\n                        enumValues.add(constant);\n                    }\n                }\n            }\n        }\n        if (enumValues.isEmpty() && constants.length > 0) {\n            int index = switch (outcome) {\n                case IMPROVEMENT -> 0;\n                case REGRESSION -> Math.min(1, constants.length - 1);\n                case INCONCLUSIVE -> Math.min(2, constants.length - 1);\n                case BELOW_THRESHOLDS -> constants.length - 1;\n            };\n            enumValues.add(constants[index]);\n        }\n        return enumValues;\n    }\n\n    @SuppressWarnings(\"unchecked\")\n    private static <T> T constructRecord(\n            Class<T> recordType,\n            Function<RecordComponent, List<Object>> candidateProvider) {\n        RecordComponent[] components = recordType.getRecordComponents();\n        if (components == null) {\n            throw new IllegalArgumentException(recordType.getName() + \" debe ser un record de dominio\");\n        }\n        Class<?>[] parameterTypes = Arrays.stream(components)\n                .map(RecordComponent::getType)\n                .toArray(Class<?>[]::new);\n        List<List<Object>> candidatesByComponent = new ArrayList<>();\n        for (RecordComponent component : components) {\n            List<Object> converted = new ArrayList<>();\n            for (Object candidate : candidateProvider.apply(component)) {\n                Object value = convertCandidate(candidate, component.getType());\n                if (value != UNSUPPORTED_VALUE && !converted.contains(value)) {\n                    converted.add(value);\n                }\n            }\n            if (converted.isEmpty()) {\n                for (Object candidate : fallbackValues(component)) {\n                    Object value = convertCandidate(candidate, component.getType());\n                    if (value != UNSUPPORTED_VALUE && !converted.contains(value)) {\n                        converted.add(value);\n                    }\n                }\n            }\n            candidatesByComponent.add(converted);\n        }\n\n        List<Object[]> combinations = new ArrayList<>();\n        combinations.add(new Object[0]);\n        for (List<Object> candidates : candidatesByComponent) {\n            List<Object[]> next = new ArrayList<>();\n            for (Object[] prefix : combinations) {\n                for (Object candidate : candidates) {\n                    Object[] combination = Arrays.copyOf(prefix, prefix.length + 1);\n                    combination[prefix.length] = candidate;\n                    next.add(combination);\n                    if (next.size() >= 512) {\n                        break;\n                    }\n                }\n                if (next.size() >= 512) {\n                    break;\n                }\n            }\n            combinations = next;\n        }\n\n        try {\n            Constructor<T> constructor = recordType.getDeclaredConstructor(parameterTypes);\n            constructor.setAccessible(true);\n            Throwable lastFailure = null;\n            for (Object[] arguments : combinations) {\n                try {\n                    return constructor.newInstance(arguments);\n                } catch (InvocationTargetException exception) {\n                    lastFailure = exception.getCause();\n                } catch (ReflectiveOperationException | IllegalArgumentException exception) {\n                    lastFailure = exception;\n                }\n            }\n            throw new IllegalStateException(\n                    \"No fue posible construir \" + recordType.getSimpleName()\n                            + \" con los valores de la evaluación\",\n                    lastFailure);\n        } catch (ReflectiveOperationException exception) {\n            throw new IllegalStateException(\n                    \"No fue posible acceder al constructor de \" + recordType.getName(), exception);\n        }\n    }\n\n    private static Object convertCandidate(Object candidate, Class<?> targetType) {\n        if (candidate == null) {\n            return null;\n        }\n        Class<?> wrapped = wrap(targetType);\n        if (wrapped.isInstance(candidate)) {\n            return candidate;\n        }\n        if (wrapped == String.class) {\n            return candidate instanceof Enum<?> enumeration ? enumeration.name() : candidate.toString();\n        }\n        if (wrapped.isEnum() && candidate instanceof String text) {\n            for (Object constant : wrapped.getEnumConstants()) {\n                if (((Enum<?>) constant).name().equalsIgnoreCase(text)) {\n                    return constant;\n                }\n            }\n            return UNSUPPORTED_VALUE;\n        }\n        if (candidate instanceof Number number) {\n            if (wrapped == Integer.class) {\n                return number.intValue();\n            }\n            if (wrapped == Long.class) {\n                return number.longValue();\n            }\n            if (wrapped == Double.class) {\n                return number.doubleValue();\n            }\n            if (wrapped == Float.class) {\n                return number.floatValue();\n            }\n            if (wrapped == Short.class) {\n                return number.shortValue();\n            }\n            if (wrapped == Byte.class) {\n                return number.byteValue();\n            }\n            if (wrapped == BigDecimal.class) {\n                return BigDecimal.valueOf(number.doubleValue());\n            }\n        }\n        if (wrapped == Boolean.class && candidate instanceof String text) {\n            return Boolean.parseBoolean(text);\n        }\n        if (wrapped == Optional.class) {\n            return candidate instanceof Optional<?> ? candidate : Optional.of(candidate);\n        }\n        return UNSUPPORTED_VALUE;\n    }\n\n    private static List<Object> fallbackValues(RecordComponent component, Object... context) {\n        Class<?> type = component.getType();\n        for (Object candidate : context) {\n            if (candidate != null && wrap(type).isInstance(candidate)) {\n                return values(candidate);\n            }\n        }\n        if (type == String.class) {\n            return values(\"N/A\");\n        }\n        if (type == Instant.class) {\n            return values(Instant.now());\n        }\n        if (type == boolean.class || type == Boolean.class) {\n            return values(false, true);\n        }\n        if (type == int.class || type == Integer.class) {\n            return values(0, 1);\n        }\n        if (type == long.class || type == Long.class) {\n            return values(0L, 1L);\n        }\n        if (type == double.class || type == Double.class) {\n            return values(0.0d, 1.0d);\n        }\n        if (List.class.isAssignableFrom(type)) {\n            return values(List.of());\n        }\n        if (type == Optional.class) {\n            return values(Optional.empty());\n        }\n        if (type.isEnum() && type.getEnumConstants().length > 0) {\n            return values(type.getEnumConstants());\n        }\n        return List.of();\n    }\n\n    private static Map<String, Object> readValues(Object record) {\n        Map<String, Object> values = new LinkedHashMap<>();\n        Class<?> type = record.getClass();\n        try {\n            if (type.isRecord()) {\n                for (RecordComponent component : type.getRecordComponents()) {\n                    Method accessor = component.getAccessor();\n                    accessor.setAccessible(true);\n                    values.put(normalize(component.getName()), accessor.invoke(record));\n                }\n                return values;\n            }\n            for (Method method : type.getMethods()) {\n                if (method.getParameterCount() == 0 && method.getReturnType() != Void.TYPE) {\n                    String name = method.getName();\n                    if (name.startsWith(\"get\") && name.length() > 3) {\n                        values.put(normalize(name.substring(3)), method.invoke(record));\n                    } else if (name.startsWith(\"is\") && name.length() > 2) {\n                        values.put(normalize(name.substring(2)), method.invoke(record));\n                    }\n                }\n            }\n            return values;\n        } catch (ReflectiveOperationException exception) {\n            throw new IllegalArgumentException(\n                    \"No fue posible leer la configuración de umbrales\", exception);\n        }\n    }\n\n    private static NamedValue findValue(\n            Map<String, Object> values,\n            Predicate<String> predicate) {\n        for (Map.Entry<String, Object> entry : values.entrySet()) {\n            if (predicate.test(entry.getKey())) {\n                return new NamedValue(entry.getKey(), entry.getValue());\n            }\n        }\n        return null;\n    }\n\n    private static double number(NamedValue value) {\n        if (value == null || !(value.value() instanceof Number number)) {\n            return Double.NaN;\n        }\n        return number.doubleValue();\n    }\n\n    private static String normalize(String value) {\n        return value.toLowerCase(Locale.ROOT)\n                .replace(\"_\", \"\")\n                .replace(\"-\", \"\")\n                .replace(\" \", \"\");\n    }\n\n    private static boolean isList(Class<?> type) {\n        return List.class.isAssignableFrom(type);\n    }\n\n    private static boolean isString(Class<?> type) {\n        return type == String.class;\n    }\n\n    private static boolean isBoolean(Class<?> type) {\n        return type == boolean.class || type == Boolean.class;\n    }\n\n    private static boolean isIntegral(Class<?> type) {\n        Class<?> wrapped = wrap(type);\n        return wrapped == Integer.class || wrapped == Long.class\n                || wrapped == Short.class || wrapped == Byte.class;\n    }\n\n    private static boolean genericTypeContains(RecordComponent component, String text) {\n        return component.getGenericType().getTypeName().contains(text);\n    }\n\n    private static Class<?> wrap(Class<?> type) {\n        if (!type.isPrimitive()) {\n            return type;\n        }\n        if (type == int.class) {\n            return Integer.class;\n        }\n        if (type == long.class) {\n            return Long.class;\n        }\n        if (type == double.class) {\n            return Double.class;\n        }\n        if (type == float.class) {\n            return Float.class;\n        }\n        if (type == boolean.class) {\n            return Boolean.class;\n        }\n        if (type == short.class) {\n            return Short.class;\n        }\n        if (type == byte.class) {\n            return Byte.class;\n        }\n        if (type == char.class) {\n            return Character.class;\n        }\n        return type;\n    }\n\n    private static List<Object> values(Object... values) {\n        return new ArrayList<>(Arrays.asList(values));\n    }\n\n    private record Stats(\n            int repetitions,\n            double meanOperations,\n            double meanElapsedNanos,\n            double meanMemoryBytes,\n            double coefficientOfVariation) {\n\n        private static Stats from(List<AlgorithmMetrics> metrics) {\n            int count = metrics.size();\n            double operations = 0.0d;\n            double elapsed = 0.0d;\n            double memory = 0.0d;\n            for (AlgorithmMetrics metric : metrics) {\n                operations += metric.comparisonCount();\n                elapsed += metric.elapsedNanos();\n                memory += metric.memoryBytesDelta();\n            }\n            double meanOperations = operations / count;\n            double meanElapsed = elapsed / count;\n            double meanMemory = memory / count;\n            double squaredDeviations = 0.0d;\n            for (AlgorithmMetrics metric : metrics) {\n                double deviation = metric.elapsedNanos() - meanElapsed;\n                squaredDeviations += deviation * deviation;\n            }\n            double standardDeviation = Math.sqrt(squaredDeviations / count);\n            double coefficient = Math.abs(meanElapsed) <= EPSILON\n                    ? (standardDeviation <= EPSILON ? 0.0d : LARGE_FINITE_VALUE)\n                    : standardDeviation / Math.abs(meanElapsed);\n            return new Stats(count, meanOperations, meanElapsed, meanMemory, coefficient);\n        }\n    }\n\n    private record ComparisonDraft(\n            int inputSize,\n            Stats baseline,\n            Stats optimized,\n            double speedup,\n            double operationReductionFactor,\n            double operationReductionPercent,\n            double memoryDeltaBytes,\n            double memoryIncreasePercent,\n            boolean timeRegression,\n            boolean memoryRegression,\n            boolean regression,\n            boolean insufficientRepetitions,\n            boolean excessiveVariability,\n            boolean withinThresholds) {\n    }\n\n    private record EvaluationDraft(\n            String reportId,\n            String algorithmId,\n            Instant generatedAt,\n            AnalysisReport baseline,\n            AnalysisReport optimized,\n            OptimizationThresholds thresholds,\n            List<MetricComparison> comparisons,\n            List<Integer> inputSizes,\n            List<Integer> regressedInputSizes,\n            List<String> limitations,\n            List<String> recommendations,\n            String summary,\n            Outcome outcome,\n            boolean thresholdsMet,\n            boolean regressionDetected,\n            boolean inconclusive,\n            double averageSpeedup,\n            double averageOperationReductionPercent,\n            double averageMemoryDelta,\n            int largestInputSize,\n            boolean largestRegression,\n            long totalBaselineOperations,\n            long totalOptimizedOperations) {\n    }\n\n    private record NamedValue(String name, Object value) {\n    }\n\n    private enum Outcome {\n        IMPROVEMENT,\n        REGRESSION,\n        INCONCLUSIVE,\n        BELOW_THRESHOLDS\n    }\n\n    private enum MemoryLimitKind {\n        NONE,\n        BYTES,\n        PERCENT,\n        RATIO\n    }\n\n    private static final class ThresholdPolicy {\n        private double minSpeedup = 1.0d;\n        private double minOperationReductionPercent = 0.0d;\n        private boolean reductionAsFraction = true;\n        private int minRepetitions = 1;\n        private double maxVariability = Double.POSITIVE_INFINITY;\n        private boolean variabilityAsPercent;\n        private MemoryLimitKind memoryLimitKind = MemoryLimitKind.NONE;\n        private double memoryLimit;\n\n        private static ThresholdPolicy from(OptimizationThresholds thresholds) {\n            Map<String, Object> values = readValues(thresholds);\n            validateRawValues(values);\n            ThresholdPolicy policy = new ThresholdPolicy();\n\n            NamedValue speedup = findValue(values,\n                    name -> name.contains(\"speedup\")\n                            && !name.contains(\"max\")\n                            && !name.contains(\"average\"));\n            if (speedup != null) {\n                double value = number(speedup);\n                if (!Double.isFinite(value) || value <= 0.0d) {\n                    throw invalid(\"minimumSpeedup debe ser finito y mayor que cero\");\n                }\n                policy.minSpeedup = value;\n            }\n\n            NamedValue repetitions = findValue(values,\n                    name -> (name.contains(\"min\") || name.contains(\"required\"))\n                            && (name.contains(\"repetition\") || name.contains(\"sample\")\n                            || name.contains(\"run\") || name.contains(\"observation\")));\n            if (repetitions == null) {\n                repetitions = findValue(values,\n                        name -> name.contains(\"repetition\") || name.contains(\"samples\"));\n            }\n            if (repetitions != null) {\n                double value = number(repetitions);\n                if (!Double.isFinite(value) || value < 1.0d) {\n                    throw invalid(\"minimumRepetitions debe ser mayor o igual que uno\");\n                }\n                policy.minRepetitions = (int) Math.ceil(value);\n            }\n\n            NamedValue variability = findValue(values,\n                    name -> name.contains(\"variability\")\n                            || name.contains(\"coefficientofvariation\")\n                            || name.equals(\"maxcv\")\n                            || name.contains(\"dispersion\"));\n            if (variability != null) {\n                double value = number(variability);\n                policy.variabilityAsPercent = variability.name().contains(\"percent\");\n                if (!Double.isFinite(value) || value < 0.0d\n                        || (policy.variabilityAsPercent && value > 100.0d)\n                        || (!policy.variabilityAsPercent && value > 1.0d)) {\n                    throw invalid(\"el límite de variabilidad está fuera de rango\");\n                }\n                policy.maxVariability = value;\n            }\n\n            NamedValue reduction = findValue(values,\n                    name -> (name.contains(\"reduction\") || name.contains(\"reduced\"))\n                            && (name.contains(\"operation\") || name.contains(\"comparison\")\n                            || name.contains(\"work\") || name.contains(\"min\")\n                            || name.contains(\"target\")));\n            if (reduction != null) {\n                policy.configureOperationReduction(reduction);\n            }\n\n            NamedValue memory = findValue(values,\n                    name -> (name.contains(\"memory\") || name.contains(\"heap\"))\n                            && !name.contains(\"baseline\") && !name.contains(\"optimized\"));\n            if (memory != null) {\n                policy.configureMemoryLimit(memory);\n            }\n            return policy;\n        }\n\n        private static void validateRawValues(Map<String, Object> values) {\n            for (Map.Entry<String, Object> entry : values.entrySet()) {\n                if (entry.getValue() == null) {\n                    throw invalid(\"el campo \" + entry.getKey() + \" no puede ser nulo\");\n                }\n                if (!(entry.getValue() instanceof Number number)) {\n                    continue;\n                }\n                double value = number.doubleValue();\n                if (!Double.isFinite(value) || value < 0.0d) {\n                    throw invalid(\"el campo \" + entry.getKey() + \" está fuera de rango\");\n                }\n                if (entry.getKey().contains(\"percent\") && value > 100.0d) {\n                    throw invalid(\"el porcentaje \" + entry.getKey() + \" no puede superar 100\");\n                }\n                if (entry.getKey().contains(\"speedup\") && value <= 0.0d) {\n                    throw invalid(\"el speedup configurado debe ser mayor que cero\");\n                }\n            }\n        }\n\n        private void configureOperationReduction(NamedValue threshold) {\n            double value = number(threshold);\n            String name = threshold.name();\n            if (!Double.isFinite(value) || value < 0.0d) {\n                throw invalid(\"la reducción mínima de operaciones no puede ser negativa\");\n            }\n            if (name.contains(\"factor\")) {\n                if (value <= 0.0d) {\n                    throw invalid(\"el factor mínimo de reducción debe ser mayor que cero\");\n                }\n                minOperationReductionPercent = (1.0d - 1.0d / value) * 100.0d;\n                reductionAsFraction = false;\n                return;\n            }\n            if (name.contains(\"percent\") || name.contains(\"percentage\")) {\n                if (value > 100.0d) {\n                    throw invalid(\"la reducción porcentual no puede superar 100\");\n                }\n                minOperationReductionPercent = value;\n                reductionAsFraction = false;\n                return;\n            }\n            if (name.contains(\"ratio\")) {\n                if (value > 1.0d) {\n                    throw invalid(\"la reducción como razón debe estar entre cero y uno\");\n                }\n                minOperationReductionPercent = value * 100.0d;\n                reductionAsFraction = true;\n                return;\n            }\n            if (value <= 1.0d) {\n                minOperationReductionPercent = value * 100.0d;\n                reductionAsFraction = true;\n            } else {\n                if (value > 100.0d) {\n                    throw invalid(\"la reducción porcentual no puede superar 100\");\n                }\n                minOperationReductionPercent = value;\n                reductionAsFraction = false;\n            }\n        }\n\n        private void configureMemoryLimit(NamedValue threshold) {\n            double value = number(threshold);\n            if (!Double.isFinite(value) || value < 0.0d) {\n                throw invalid(\"el límite de memoria no puede ser negativo\");\n            }\n            String name = threshold.name();\n            if (name.contains(\"percent\") || name.contains(\"percentage\")) {\n                if (value > 100.0d) {\n                    throw invalid(\"el porcentaje de memoria no puede superar 100\");\n                }\n                memoryLimitKind = MemoryLimitKind.PERCENT;\n            } else if (name.contains(\"ratio\") || name.contains(\"factor\")) {\n                memoryLimitKind = MemoryLimitKind.RATIO;\n            } else if (threshold.value() instanceof Byte\n                    || threshold.value() instanceof Short\n                    || threshold.value() instanceof Integer\n                    || threshold.value() instanceof Long\n                    || name.contains(\"byte\")) {\n                memoryLimitKind = MemoryLimitKind.BYTES;\n            } else if (value <= 1.0d) {\n                memoryLimitKind = MemoryLimitKind.RATIO;\n            } else {\n                memoryLimitKind = MemoryLimitKind.PERCENT;\n            }\n            memoryLimit = value;\n        }\n\n        private boolean memoryWithin(\n                double baselineMemory,\n                double optimizedMemory,\n                double memoryDelta,\n                double memoryIncreasePercent) {\n            return switch (memoryLimitKind) {\n                case NONE -> true;\n                case BYTES -> memoryDelta <= memoryLimit + EPSILON;\n                case PERCENT -> memoryIncreasePercent <= memoryLimit + EPSILON;\n                case RATIO -> memoryIncreasePercent / 100.0d <= memoryLimit + EPSILON;\n            };\n        }\n\n        private static IllegalArgumentException invalid(String detail) {\n            return new IllegalArgumentException(\"Umbrales de optimización inválidos: \" + detail);\n        }\n    }\n}\n<<<END FILE>>>

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/model/FrequencyReport.java ===
package com.pragma.algorithms.domain.model;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Resultado inmutable del análisis de frecuencias de una muestra de
 * identificadores. Conserva el conteo completo de cada valor, las modas
 * determinadas y el trabajo instrumentado del algoritmo.
 *
 * <p>La lista de modas puede estar vacía únicamente cuando no existen
 * frecuencias. Las colecciones expuestas son copias defensivas y no admiten
 * modificaciones, por lo que el informe puede compartirse entre la capa de
 * aplicación y los adaptadores de persistencia sin efectos laterales.</p>
 *
 * @param frequencies frecuencia absoluta de cada identificador observado
 * @param modes identificadores con la frecuencia máxima
 * @param operationCount operaciones realizadas durante el análisis
 */
public record FrequencyReport(
        Map<Integer, Integer> frequencies,
        List<Integer> modes,
        long operationCount) {

    public FrequencyReport {
        Objects.requireNonNull(frequencies, "frequencies no puede ser nulo");
        Objects.requireNonNull(modes, "modes no puede ser nulo");
        if (operationCount < 0) {
            throw new IllegalArgumentException(
                    "operationCount no puede ser negativo: " + operationCount);
        }
        for (Map.Entry<Integer, Integer> entry : frequencies.entrySet()) {
            if (entry.getKey() == null) {
                throw new IllegalArgumentException("frequencies no puede contener claves nulas");
            }
            if (entry.getValue() == null || entry.getValue() <= 0) {
                throw new IllegalArgumentException(
                        "frequencies solo admite conteos enteros positivos");
            }
        }
        for (Integer mode : modes) {
            if (mode == null) {
                throw new IllegalArgumentException("modes no puede contener valores nulos");
            }
            if (!frequencies.containsKey(mode)) {
                throw new IllegalArgumentException(
                        "toda moda debe existir en frequencies: " + mode);
            }
        }
        if (frequencies.isEmpty() && !modes.isEmpty()) {
            throw new IllegalArgumentException(
                    "una muestra sin frecuencias no puede declarar modas");
        }
        frequencies = Map.copyOf(frequencies);
        modes = List.copyOf(modes);
    }

    /**
     * Constructor de conveniencia para llamadores que ya conocen el tamaño de
     * la muestra. El tamaño se contrasta con la suma de frecuencias para
     * impedir informes internamente inconsistentes.
     *
     * @param frequencies frecuencia absoluta de cada identificador
     * @param modes identificadores con la frecuencia máxima
     * @param operationCount operaciones realizadas
     * @param inputSize cantidad de elementos procesados
     */
    public FrequencyReport(
            Map<Integer, Integer> frequencies,
            List<Integer> modes,
            long operationCount,
            int inputSize) {
        this(frequencies, modes, operationCount);
        if (inputSize < 0) {
            throw new IllegalArgumentException(
                    "inputSize no puede ser negativo: " + inputSize);
        }
        if (inputSize != inputSize()) {
            throw new IllegalArgumentException(
                    "inputSize no coincide con la suma de frequencies: " + inputSize);
        }
    }

    /**
     * Devuelve una moda representativa cuando existe. Si el informe conserva
     * varios valores empatados, se respeta el orden determinista de la lista.
     *
     * @return primera moda registrada o vacío cuando la muestra no tenía datos
     */
    public Optional<Integer> mode() {
        return modes.stream().findFirst();
    }

    /**
     * Indica si el análisis produjo al menos una moda.
     *
     * @return {@code true} cuando la lista de modas no está vacía
     */
    public boolean hasModes() {
        return !modes.isEmpty();
    }

    /**
     * Cantidad de valores distintos observados, sin contar repeticiones.
     *
     * @return número de entradas del mapa de frecuencias
     */
    public int distinctValueCount() {
        return frequencies.size();
    }

    /**
     * Reconstruye el tamaño de entrada a partir de las frecuencias, evitando
     * duplicar ese dato como estado del record.
     *
     * @return suma de todas las frecuencias
     */
    public int inputSize() {
        long total = frequencies.values().stream()
                .mapToLong(Integer::longValue)
                .sum();
        return Math.toIntExact(total);
    }

    /**
     * Consulta el conteo de un identificador sin exponer el mapa interno.
     *
     * @param value identificador consultado
     * @return frecuencia del identificador o cero si no fue observado
     */
    public int frequencyOf(int value) {
        return frequencies.getOrDefault(value, 0);
    }

    /**
     * Calcula el trabajo promedio instrumentado por elemento procesado.
     *
     * @return operaciones por elemento o cero cuando la muestra está vacía
     */
    public double operationsPerElement() {
        int size = inputSize();
        return size == 0 ? 0.0d : (double) operationCount / size;
    }

    /**
     * Indica si el informe corresponde a una muestra sin elementos.
     *
     * @return {@code true} cuando no hay frecuencias ni modas
     */
    public boolean isEmpty() {
        return frequencies.isEmpty();
    }
}

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/model/MetricComparison.java ===
package com.pragma.algorithms.domain.model;

import java.util.Objects;

/**
 * Resultado comparativo de una línea base y una implementación optimizada para
 * un mismo tamaño de entrada. Conserva speedup, reducción de trabajo, variación
 * de memoria y el outcome para que una regresión no desaparezca detrás de un
 * promedio agregado.
 *
 * @param inputSize cantidad de elementos de las muestras emparejadas
 * @param speedup factor de tiempo línea base / optimizado
 * @param operationReductionPercent porcentaje de reducción de operaciones
 * @param memoryDeltaBytes variación de memoria; un valor positivo implica mayor consumo
 * @param outcome clasificación textual de la comparación
 */
public record MetricComparison(
        int inputSize,
        double speedup,
        double operationReductionPercent,
        long memoryDeltaBytes,
        String outcome) {

    public MetricComparison {
        if (inputSize < 0) {
            throw new IllegalArgumentException("inputSize no puede ser negativo: " + inputSize);
        }
        if (Double.isNaN(speedup) || speedup < 0.0d) {
            throw new IllegalArgumentException("speedup debe ser un número no negativo: " + speedup);
        }
        if (Double.isNaN(operationReductionPercent)) {
            throw new IllegalArgumentException("operationReductionPercent no puede ser NaN");
        }
        if (Double.isFinite(operationReductionPercent) && operationReductionPercent > 100.0d) {
            throw new IllegalArgumentException(
                    "operationReductionPercent no puede superar 100: " + operationReductionPercent);
        }
        outcome = normalizeOutcome(outcome);
    }

    public MetricComparison(
            int inputSize,
            double speedup,
            double operationReductionPercent,
            long memoryDeltaBytes,
            Object outcome) {
        this(
                inputSize,
                speedup,
                operationReductionPercent,
                memoryDeltaBytes,
                normalizeOutcome(outcome));
    }

    /**
     * Verifica los tres criterios objetivos de la comparación contra los
     * umbrales configurados, sin sustituir el outcome informado por el evaluador.
     *
     * @param thresholds umbrales de aceptación
     * @return {@code true} si speedup, operaciones y memoria cumplen
     */
    public boolean meets(OptimizationThresholds thresholds) {
        Objects.requireNonNull(thresholds, "thresholds no puede ser nulo");
        return speedup >= thresholds.minSpeedup()
                && operationReductionPercent >= thresholds.minOperationReductionPercent()
                && memoryDeltaBytes <= thresholds.maxMemoryIncreaseBytes();
    }

    public boolean isRegression() {
        if (isInconclusive()) {
            return false;
        }
        return outcomeContains("REGRES", "EMPEOR", "WORS", "FAIL")
                || speedup < 1.0d
                || operationReductionPercent < 0.0d;
    }

    public boolean isImprovement() {
        if (isInconclusive() || isRegression()) {
            return false;
        }
        return outcomeContains("MEJOR", "IMPROV", "CUMPLE", "SUCCESS")
                || (speedup >= 1.0d && operationReductionPercent >= 0.0d);
    }

    public boolean isInconclusive() {
        return outcomeContains("INCONCLUS", "NO_CONCLUYENTE", "NO CONCLUYENTE", "INDETERMIN");
    }

    public long memoryIncreaseBytes() {
        return Math.max(0L, memoryDeltaBytes);
    }

    public long memoryReductionBytes() {
        return Math.max(0L, -memoryDeltaBytes);
    }

    public double operationReductionRatio() {
        return operationReductionPercent / 100.0d;
    }

    public String describe() {
        return "inputSize=" + inputSize
                + ", speedup=" + speedup
                + ", operationReductionPercent=" + operationReductionPercent
                + ", memoryDeltaBytes=" + memoryDeltaBytes
                + ", outcome=" + outcome;
    }

    private boolean outcomeContains(String... tokens) {
        for (String token : tokens) {
            if (containsIgnoreCase(outcome, token)) {
                return true;
            }
        }
        return false;
    }

    private static boolean containsIgnoreCase(String text, String token) {
        int lastStart = text.length() - token.length();
        for (int start = 0; start <= lastStart; start++) {
            if (text.regionMatches(true, start, token, 0, token.length())) {
                return true;
            }
        }
        return false;
    }

    private static String normalizeOutcome(Object value) {
        Objects.requireNonNull(value, "outcome no puede ser nulo");
        String normalized = value instanceof Enum<?> enumValue
                ? enumValue.name()
                : value.toString();
        normalized = normalized.trim();
        if (normalized.isBlank()) {
            throw new IllegalArgumentException("outcome no puede estar vacío");
        }
        return normalized;
    }
}

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/model/EvaluationReport.java ===
package com.pragma.algorithms.domain.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Informe de la fase de evaluación. Relaciona las comparaciones emparejadas por
 * tamaño con un outcome global, los límites del experimento y las
 * recomendaciones; las colecciones se copian para que el reporte sea inmutable
 * y seguro de persistir.
 *
 * @param reportId identificador único del informe
 * @param generatedAt instante de generación
 * @param outcome clasificación global de la evaluación
 * @param comparisons comparaciones por tamaño de entrada
 * @param limits restricciones de validez de la medición
 * @param recommendations acciones sugeridas a partir de los resultados
 */
public record EvaluationReport(
        String reportId,
        Instant generatedAt,
        String outcome,
        List<MetricComparison> comparisons,
        List<String> limits,
        List<String> recommendations) implements Report {

    public EvaluationReport {
        Report.validateIdentity(reportId, generatedAt);
        outcome = normalizeOutcome(outcome);
        Objects.requireNonNull(comparisons, "comparisons no puede ser nulo");
        Objects.requireNonNull(limits, "limits no puede ser nulo");
        Objects.requireNonNull(recommendations, "recommendations no puede ser nulo");
        if (comparisons.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("comparisons no puede contener elementos nulos");
        }
        validateTextList(limits, "limits");
        validateTextList(recommendations, "recommendations");
        comparisons = List.copyOf(comparisons);
        limits = List.copyOf(limits);
        recommendations = List.copyOf(recommendations);
    }

    public EvaluationReport(
            String reportId,
            Instant generatedAt,
            Object outcome,
            List<MetricComparison> comparisons,
            List<String> limits,
            List<String> recommendations) {
        this(
                reportId,
                generatedAt,
                normalizeOutcome(outcome),
                comparisons,
                limits,
                recommendations);
    }

    public Optional<MetricComparison> comparisonForInputSize(int inputSize) {
        return comparisons.stream()
                .filter(comparison -> comparison.inputSize() == inputSize)
                .findFirst();
    }

    public List<MetricComparison> regressions() {
        return comparisons.stream()
                .filter(MetricComparison::isRegression)
                .toList();
    }

    public List<MetricComparison> inconclusiveComparisons() {
        return comparisons.stream()
                .filter(MetricComparison::isInconclusive)
                .toList();
    }

    public boolean hasRegressions() {
        boolean explicitlyClean = containsIgnoreCase(outcome, "SIN_REGRES")
                || containsIgnoreCase(outcome, "NO_REGRESSION")
                || containsIgnoreCase(outcome, "WITHOUT_REGRESSION");
        if (!explicitlyClean && outcomeContains("REGRES", "EMPEOR", "WORS", "FAIL")) {
            return true;
        }
        return comparisons.stream().anyMatch(MetricComparison::isRegression);
    }

    public boolean hasInconclusiveResults() {
        return outcomeContains("INCONCLUS", "NO_CONCLUYENTE", "NO CONCLUYENTE", "INDETERMIN")
                || comparisons.stream().anyMatch(MetricComparison::isInconclusive);
    }

    public boolean allComparisonsMeet(OptimizationThresholds thresholds) {
        Objects.requireNonNull(thresholds, "thresholds no puede ser nulo");
        return !comparisons.isEmpty()
                && comparisons.stream().allMatch(comparison -> comparison.meets(thresholds));
    }

    public double averageSpeedup() {
        return comparisons.stream()
                .mapToDouble(MetricComparison::speedup)
                .average()
                .orElse(0.0d);
    }

    public double minimumSpeedup() {
        return comparisons.stream()
                .mapToDouble(MetricComparison::speedup)
                .min()
                .orElse(0.0d);
    }

    public long maximumMemoryIncreaseBytes() {
        return comparisons.stream()
                .mapToLong(MetricComparison::memoryIncreaseBytes)
                .max()
                .orElse(0L);
    }

    public int comparedInputSizes() {
        return comparisons.size();
    }

    public boolean hasRecommendations() {
        return !recommendations.isEmpty();
    }

    public EvaluationReport withLimit(String limit) {
        Objects.requireNonNull(limit, "limit no puede ser nulo");
        if (limit.isBlank()) {
            throw new IllegalArgumentException("limit no puede estar vacío");
        }
        List<String> updated = new ArrayList<>(limits);
        updated.add(limit);
        return new EvaluationReport(reportId, generatedAt, outcome, comparisons, updated, recommendations);
    }

    public EvaluationReport withRecommendation(String recommendation) {
        Objects.requireNonNull(recommendation, "recommendation no puede ser nulo");
        if (recommendation.isBlank()) {
            throw new IllegalArgumentException("recommendation no puede estar vacío");
        }
        List<String> updated = new ArrayList<>(recommendations);
        updated.add(recommendation);
        return new EvaluationReport(reportId, generatedAt, outcome, comparisons, limits, updated);
    }

    private boolean outcomeContains(String... tokens) {
        for (String token : tokens) {
            if (containsIgnoreCase(outcome, token)) {
                return true;
            }
        }
        return false;
    }

    private static boolean containsIgnoreCase(String text, String token) {
        int lastStart = text.length() - token.length();
        for (int start = 0; start <= lastStart; start++) {
            if (text.regionMatches(true, start, token, 0, token.length())) {
                return true;
            }
        }
        return false;
    }

    private static void validateTextList(List<String> values, String fieldName) {
        if (values.stream().anyMatch(value -> value == null || value.isBlank())) {
            throw new IllegalArgumentException(
                    fieldName + " no puede contener textos nulos o vacíos");
        }
    }

    private static String normalizeOutcome(Object value) {
        Objects.requireNonNull(value, "outcome no puede ser nulo");
        String normalized = value instanceof Enum<?> enumValue
                ? enumValue.name()
                : value.toString();
        normalized = normalized.trim();
        if (normalized.isBlank()) {
            throw new IllegalArgumentException("outcome no puede estar vacío");
        }
        return normalized;
    }
}

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/model/OptimizationThresholds.java ===
package com.pragma.algorithms.domain.model;

import java.util.Objects;

/**
 * Umbrales objetivos para aceptar una optimización: speedup mínimo, reducción
 * porcentual mínima de operaciones y aumento máximo de memoria. La validación
 * impide valores NaN, infinitos o combinaciones que no puedan evaluarse.
 *
 * @param minSpeedup factor mínimo aceptable; debe ser finito y mayor que cero
 * @param minOperationReductionPercent reducción mínima en el intervalo [0, 100]
 * @param maxMemoryIncreaseBytes aumento máximo de memoria en bytes, no negativo
 */
public record OptimizationThresholds(
        double minSpeedup,
        double minOperationReductionPercent,
        long maxMemoryIncreaseBytes) {

    public static final double MIN_OPERATION_REDUCTION = 0.0d;
    public static final double MAX_OPERATION_REDUCTION = 100.0d;

    public OptimizationThresholds {
        if (!Double.isFinite(minSpeedup) || minSpeedup <= 0.0d) {
            throw new IllegalArgumentException(
                    "minSpeedup debe ser finito y mayor que cero: " + minSpeedup);
        }
        if (!Double.isFinite(minOperationReductionPercent)
                || minOperationReductionPercent < MIN_OPERATION_REDUCTION
                || minOperationReductionPercent > MAX_OPERATION_REDUCTION) {
            throw new IllegalArgumentException(
                    "minOperationReductionPercent debe estar entre 0 y 100: "
                            + minOperationReductionPercent);
        }
        if (maxMemoryIncreaseBytes < 0L) {
            throw new IllegalArgumentException(
                    "maxMemoryIncreaseBytes no puede ser negativo: " + maxMemoryIncreaseBytes);
        }
    }

    public OptimizationThresholds(
            double minSpeedup,
            double minOperationReductionPercent,
            double maxMemoryIncreaseBytes) {
        this(
                minSpeedup,
                minOperationReductionPercent,
                toMemoryBudget(maxMemoryIncreaseBytes));
    }

    public static OptimizationThresholds permissive() {
        return new OptimizationThresholds(1.0d, 0.0d, Long.MAX_VALUE);
    }

    public boolean isMetBy(MetricComparison comparison) {
        Objects.requireNonNull(comparison, "comparison no puede ser nulo");
        return comparison.meets(this);
    }

    public boolean acceptsSpeedup(double speedup) {
        return !Double.isNaN(speedup) && speedup >= minSpeedup;
    }

    public boolean acceptsOperationReduction(double operationReductionPercent) {
        return !Double.isNaN(operationReductionPercent)
                && operationReductionPercent >= minOperationReductionPercent;
    }

    public boolean acceptsMemoryDelta(long memoryDeltaBytes) {
        return memoryDeltaBytes <= maxMemoryIncreaseBytes;
    }

    public boolean isStrict() {
        return minSpeedup > 1.0d
                || minOperationReductionPercent > 0.0d
                || maxMemoryIncreaseBytes < Long.MAX_VALUE;
    }

    public String describe() {
        return "minSpeedup=" + minSpeedup
                + ", minOperationReductionPercent=" + minOperationReductionPercent
                + ", maxMemoryIncreaseBytes=" + maxMemoryIncreaseBytes;
    }

    private static long toMemoryBudget(double value) {
        if (!Double.isFinite(value) || value < 0.0d) {
            throw new IllegalArgumentException(
                    "maxMemoryIncreaseBytes debe ser finito y no negativo: " + value);
        }
        if (value >= (double) Long.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        return (long) value;
    }
}

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/port/BaselineAlgorithm.java ===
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

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/port/ExecutionClock.java ===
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

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/port/MemoryMeter.java ===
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

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/port/ReportSink.java ===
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

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/port/ReportFileWriter.java ===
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

// === ARCHIVO: src/main/java/com/pragma/algorithms/domain/exception/ReportPersistenceException.java ===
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

// === ARCHIVO: src/main/java/com/pragma/algorithms/infrastructure/config/ReportStorageProperties.java ===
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

// === ARCHIVO: src/main/resources/application.yml ===
server:
  port: ${SERVER_PORT:8080}
  shutdown: graceful

spring:
  application:
    name: algorithm-optimization
  lifecycle:
    timeout-per-shutdown-phase: 20s
  jackson:
    serialization:
      write-dates-as-timestamps: false
    default-property-inclusion: non_null

management:
  endpoints:
    web:
      base-path: /actuator
      exposure:
        include: health,info
  endpoint:
    health:
      show-details: when_authorized
      probes:
        enabled: true
  info:
    env:
      enabled: true

info:
  application:
    name: Optimizacion de algoritmos
    description: Analisis y comparacion de algoritmos para transacciones financieras
    java-version: 21

app:
  reports:
    # El adaptador de persistencia utiliza este directorio para los informes JSON.
    directory: ${APP_REPORTS_DIRECTORY:./reports}
  demo:
    # Se desactiva por defecto para no ejecutar mediciones costosas en cada arranque.
    # Puede habilitarse con APP_DEMO_ENABLED=true o --app.demo.enabled=true.
    enabled: ${APP_DEMO_ENABLED:false}

logging:
  level:
    root: INFO
    com.pragma.algorithms: INFO

---
spring:
  config:
    activate:
      on-profile: demo

app:
  demo:
    enabled: true

// === ARCHIVO: src/main/java/com/pragma/algorithms/infrastructure/persistence/FileReportAdapter.java ===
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

// === ARCHIVO: src/main/java/com/pragma/algorithms/AlgorithmOptimizationApplication.java ===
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
```
