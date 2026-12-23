# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Optimización de algoritmos en Java**.

| | |
|---|---|
| Tema | Algoritmos eficientes |
| Nivel | advanced-l2 |
| Chapter | Backend |
| Especialidad | Java |
| Stack | Java / Spring Boot 3.5 |
| Patron arquitectonico | hexagonal/clean por capas: modelos y puertos en domain, algoritmos y orquestación en application, y benchmarks, reloj, memoria y persistencia en infrastructure |
| Tiempo estimado | 12 horas |

## Herramientas

- **Cálculo Big O**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz`
- `clase con @SpringBootApplication`
- `application.yml en src/main/resources`
- `capa de dominio con entidades y puertos`
- `capa de aplicacion con casos de uso`
- `capa de infraestructura con adaptadores y @RestController`

Trampas conocidas:

- TODA `<version>` del pom va con tres segmentos: la del parent (ej. `3.5.6`) y la de cada dependencia que la lleve (ej. Resilience4j `2.2.0`). `3.4` y `2.0` no existen como artefacto y el build muere resolviendo dependencias.
- Las dependencias que el parent POM gestiona van SIN `<version>`: `spring-boot-starter-web`, `-data-jpa`, `-validation`, `-test`, etc.
- Resilience4j publica un artefacto por linea de Spring Boot. Con Spring Boot 3 va `resilience4j-spring-boot3` con version de tres segmentos (ej. `2.2.0`, no `2.0`). `resilience4j-spring-boot2` es de Spring Boot 2 y rompe el arranque.
- Si usas anotaciones de validacion (`@NotNull`, `@Size`, `@Positive`) declara `spring-boot-starter-validation`: el starter web no las trae.
- El `spring-boot-maven-plugin` tiene que estar en `<build><plugins>` o no se empaqueta ejecutable.
- Spring Boot 3 usa `jakarta.*`, nunca `javax.*`.
- Cada archivo empieza con su `package` y con un `import` por cada clase del proyecto que viva en otro paquete. Usar `PaymentService` desde `infrastructure` sin `import com.x.application.PaymentService` no compila.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- com.fasterxml.jackson.core:jackson-databind
- org.springframework.boot:spring-boot-starter-actuator

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` y mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 2 — Implementación de algoritmos eficientes**: Código fuente de los algoritmos mejorados y pruebas unitarias que verifican su funcionalidad y eficiencia.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/com/pragma/algorithms/application/optimization/SetDuplicateDetector.java` — La pieza p3 (fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/com/pragma/algorithms/application/optimization/MapFrequencyAnalyzer.java` — La pieza p4 (fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f2 — Implementación de algoritmos eficientes | detección de duplicados con HashSet y costo esperado lineal | `src/main/java/com/pragma/algorithms/application/optimization/SetDuplicateDetector.java:SetDuplicateDetector` | La detección de duplicados usa Set y presenta un recorrido esperado lineal, sin comparaciones par a par.; El cálculo de frecuencias y de la moda usa Map, conserva todos los conteos y presenta costo esperado lineal.; Las entradas nulas se rechazan de forma explícita y las colecciones vacías o unitarias no generan falsos positivos ni modas inexistentes.; Los resultados funcionales coinciden con la línea base y las pruebas comparan también el crecimiento del número de operaciones. | — | — |
| f2 — Implementación de algoritmos eficientes | conteo de frecuencias y selección de moda con HashMap | `src/main/java/com/pragma/algorithms/application/optimization/MapFrequencyAnalyzer.java:MapFrequencyAnalyzer` | La detección de duplicados usa Set y presenta un recorrido esperado lineal, sin comparaciones par a par.; El cálculo de frecuencias y de la moda usa Map, conserva todos los conteos y presenta costo esperado lineal.; Las entradas nulas se rechazan de forma explícita y las colecciones vacías o unitarias no generan falsos positivos ni modas inexistentes.; Los resultados funcionales coinciden con la línea base y las pruebas comparan también el crecimiento del número de operaciones. | — | — |

Fases retiradas de este reto: f1 — owner-incomplete; f3 — owner-incomplete.

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| CRISTIAN, debe mejorar su algoritmia en java, aprendiendo a usar estructuras de datos mas eficientes como set y map. | chequeo estatico (code): exige `Set`, `Map`, `HashSet`, `HashMap` | Verificada |

## Lo que falta y tenes que completar

### 1. Referencias colgando (10)

Salieron de un analisis estatico del codigo que SI esta en el repo. Cada una rompe la compilacion:

- [ ] `src/main/java/com/pragma/algorithms/application/analysis/BaselineAlgorithmAnalyzer.java` — `LongReading.read`
      Se invoca `read` sobre `LongReading`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- [ ] `src/main/java/com/pragma/algorithms/application/analysis/BaselineAlgorithmAnalyzer.java` — `BaselineAlgorithm.getClass`
      Se invoca `getClass` sobre `BaselineAlgorithm`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- [ ] `src/main/java/com/pragma/algorithms/application/analysis/BaselineAlgorithmAnalyzer.java` — `ExecutionClock.getClass`
      Se invoca `getClass` sobre `ExecutionClock`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- [ ] `src/main/java/com/pragma/algorithms/application/analysis/BaselineAlgorithmAnalyzer.java` — `MemoryMeter.getClass`
      Se invoca `getClass` sobre `MemoryMeter`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- [ ] `src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java` — `AnalysisReport.isEmpty`
      Se invoca `isEmpty` sobre `AnalysisReport`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- [ ] `src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java` — `AnalysisReport.keySet`
      Se invoca `keySet` sobre `AnalysisReport`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- [ ] `src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java` — `AnalysisReport.meanOperations`
      Se invoca `meanOperations` sobre `AnalysisReport`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- [ ] `src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java` — `AnalysisReport.meanMemoryBytes`
      Se invoca `meanMemoryBytes` sobre `AnalysisReport`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- [ ] `src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java` — `AnalysisReport.meanElapsedNanos`
      Se invoca `meanElapsedNanos` sobre `AnalysisReport`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.
- [ ] `src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java` — `AnalysisReport.repetitions`
      Se invoca `repetitions` sobre `AnalysisReport`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.

### Presentes (25)

- `pom.xml`
- `src/main/java/com/pragma/algorithms/domain/model/AlgorithmSample.java`
- `src/main/java/com/pragma/algorithms/domain/model/AlgorithmMetrics.java`
- `src/main/java/com/pragma/algorithms/domain/model/BaselineExecution.java`
- `src/main/java/com/pragma/algorithms/domain/model/Report.java`
- `src/main/java/com/pragma/algorithms/domain/model/AnalysisReport.java`
- `src/main/java/com/pragma/algorithms/domain/model/DuplicateDetectionResult.java`
- `src/main/java/com/pragma/algorithms/application/analysis/BaselineAlgorithmAnalyzer.java`
- `src/main/java/com/pragma/algorithms/application/optimization/SetDuplicateDetector.java`
- `src/main/java/com/pragma/algorithms/application/optimization/MapFrequencyAnalyzer.java`
- `src/main/java/com/pragma/algorithms/application/evaluation/OptimizationImpactEvaluator.java`
- `src/main/java/com/pragma/algorithms/domain/model/FrequencyReport.java`
- `src/main/java/com/pragma/algorithms/domain/model/MetricComparison.java`
- `src/main/java/com/pragma/algorithms/domain/model/EvaluationReport.java`
- `src/main/java/com/pragma/algorithms/domain/model/OptimizationThresholds.java`
- `src/main/java/com/pragma/algorithms/domain/port/BaselineAlgorithm.java`
- `src/main/java/com/pragma/algorithms/domain/port/ExecutionClock.java`
- `src/main/java/com/pragma/algorithms/domain/port/MemoryMeter.java`
- `src/main/java/com/pragma/algorithms/domain/port/ReportSink.java`
- `src/main/java/com/pragma/algorithms/domain/port/ReportFileWriter.java`
- `src/main/java/com/pragma/algorithms/domain/exception/ReportPersistenceException.java`
- `src/main/java/com/pragma/algorithms/infrastructure/config/ReportStorageProperties.java`
- `src/main/resources/application.yml`
- `src/main/java/com/pragma/algorithms/infrastructure/persistence/FileReportAdapter.java`
- `src/main/java/com/pragma/algorithms/AlgorithmOptimizationApplication.java`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/pragma/algorithms` (presente)
- `src/main/java/com/pragma/algorithms/domain/model` (presente)
- `src/main/java/com/pragma/algorithms/domain/port` (presente)
- `src/main/java/com/pragma/algorithms/domain/exception` (presente)
- `src/main/java/com/pragma/algorithms/application/analysis` (presente)
- `src/main/java/com/pragma/algorithms/application/optimization` (presente)
- `src/main/java/com/pragma/algorithms/application/evaluation` (presente)
- `src/main/java/com/pragma/algorithms/infrastructure/benchmark` (ausente)
- `src/main/java/com/pragma/algorithms/infrastructure/persistence` (presente)
- `src/main/java/com/pragma/algorithms/infrastructure/config` (presente)
- `src/main/java/com/pragma/algorithms/infrastructure/demo` (ausente)
- `src/main/resources` (presente)
- `src/test/java/com/pragma/algorithms` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- El patron es **hexagonal/clean por capas: modelos y puertos en domain, algoritmos y orquestación en application, y benchmarks, reloj, memoria y persistencia en infrastructure**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2
- Brecha que el reto ataca: CONSTRUYE algoritmos eficientes, reconociendo los límites y costo computacional del código que construye.

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
