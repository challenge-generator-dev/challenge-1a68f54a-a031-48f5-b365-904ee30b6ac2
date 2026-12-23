# Optimización de algoritmos en Java

El sistema de procesamiento de transacciones financieras requiere algoritmos eficientes para manejar grandes volúmenes de datos. Debes mejorar la eficiencia de los algoritmos existentes utilizando estructuras de datos más eficientes como Set y Map en Java. El objetivo es reducir el tiempo de ejecución y el costo computacional de las operaciones.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Algoritmos eficientes |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 12 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y ejecutar el comando de verificación antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Si el comando falla, revisa el mensaje: puede deberse a bloques de práctica (`TODO(reto)`) todavía vacíos; el resto del repositorio no debería romperlo.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** Ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`; debe terminar sin errores. Si falla, revisa el mensaje antes de tocar código.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 2: Implementación de algoritmos eficientes

**Objetivo:** Reemplazar los algoritmos ineficientes con versiones más eficientes utilizando Set y Map.

**Tiempo estimado:** 6 horas

**Instrucciones:**

- Seleccionar los algoritmos identificados en la fase anterior que requieren mejora.
- Implementar versiones más eficientes de estos algoritmos utilizando Set y Map en Java.
- Verificar que los nuevos algoritmos cumplan con los requisitos funcionales del sistema.

**Entregable:** Código fuente de los algoritmos mejorados y pruebas unitarias que verifican su funcionalidad y eficiencia.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda considerar el cálculo Big O al implementar los nuevos algoritmos.
- Utiliza pruebas unitarias para verificar la correcta implementación de los algoritmos.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son las estructuras de datos Set y Map y cómo se utilizan en Java?
- **paraQueSirve**: ¿Para qué sirven las estructuras de datos Set y Map en la optimización de algoritmos?
- **comoSeUsa**: ¿Cómo se implementan y utilizan las estructuras de datos Set y Map en la mejora de algoritmos?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar algoritmos eficientes utilizando Set y Map?
- **queDecisionesImplica**: ¿Qué decisiones implica la elección de estructuras de datos para la optimización de algoritmos?

## Criterios de Evaluacion

- Análisis detallado de algoritmos existentes y identificación de áreas de mejora.
- Implementación de algoritmos eficientes utilizando Set y Map en Java.
- Evaluación del impacto de los nuevos algoritmos en el rendimiento del sistema.
- Realización de optimizaciones adicionales si es necesario y verificación de su impacto.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f2 — Implementación de algoritmos eficientes | detección de duplicados con HashSet y costo esperado lineal | `src/main/java/com/pragma/algorithms/application/optimization/SetDuplicateDetector.java:SetDuplicateDetector` | La detección de duplicados usa Set y presenta un recorrido esperado lineal, sin comparaciones par a par.; El cálculo de frecuencias y de la moda usa Map, conserva todos los conteos y presenta costo esperado lineal.; Las entradas nulas se rechazan de forma explícita y las colecciones vacías o unitarias no generan falsos positivos ni modas inexistentes.; Los resultados funcionales coinciden con la línea base y las pruebas comparan también el crecimiento del número de operaciones. | — | — |
| f2 — Implementación de algoritmos eficientes | conteo de frecuencias y selección de moda con HashMap | `src/main/java/com/pragma/algorithms/application/optimization/MapFrequencyAnalyzer.java:MapFrequencyAnalyzer` | La detección de duplicados usa Set y presenta un recorrido esperado lineal, sin comparaciones par a par.; El cálculo de frecuencias y de la moda usa Map, conserva todos los conteos y presenta costo esperado lineal.; Las entradas nulas se rechazan de forma explícita y las colecciones vacías o unitarias no generan falsos positivos ni modas inexistentes.; Los resultados funcionales coinciden con la línea base y las pruebas comparan también el crecimiento del número de operaciones. | — | — |

Fases retiradas de este reto: f1 — owner-incomplete; f3 — owner-incomplete.

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| CRISTIAN, debe mejorar su algoritmia en java, aprendiendo a usar estructuras de datos mas eficientes como set y map. | chequeo estatico (code): exige `Set`, `Map`, `HashSet`, `HashMap` | Verificada |

## Herramientas

- **Cálculo Big O**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Verificacion

Ejecuta este comando; debe terminar sin errores. Si falla, revisa el mensaje antes de tocar codigo:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
