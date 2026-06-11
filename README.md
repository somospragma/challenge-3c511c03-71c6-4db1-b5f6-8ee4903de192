# Implementación de un Sistema de Procesamiento de Eventos Reactivo

En el contexto de una plataforma de préstamos hipotecarios, debes diseñar y construir un sistema que procese eventos de solicitudes de préstamo provenientes de tres canales distintos: web, móvil y agente. El sistema debe mantener la resiliencia, escalabilidad y confiabilidad, asegurando que cada solicitud se registre una sola vez (idempotencia) y se maneje correctamente ante fallos temporales de los servicios externos involucrados (buró de crédito y motor antifraude).

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Programación Reactiva |
| **Nivel** | junior-l1 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Configuración del Canal de Entrada

**Objetivo:** Establecer un canal de entrada que acepte y persista solicitudes de préstamo con garantía de idempotencia.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- El sistema debe aceptar solicitudes de préstamo desde los tres canales declarados.
- Cada solicitud debe registrarse con una clave de idempotencia para evitar duplicados.
- El sistema debe devolver la misma respuesta ante reintentos con la misma clave dentro de 24 horas.

**Entregable:** Canal de entrada operativo que persiste solicitudes con idempotencia.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo garantizar que cada solicitud se registre solo una vez.
- Piensa en cómo manejar reintentos y asegurar consistencia.

</details>

### Fase 2: Consolidación de Canales

**Objetivo:** Integrar los tres canales de entrada sin pérdida de datos ante backpressure de uno de ellos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- El sistema debe consolidar solicitudes de los tres canales sin pérdida de datos.
- Maneja correctamente la backpressure de uno de los canales sin afectar los otros.
- Asegura que todas las solicitudes se persistan y se envíen al sistema de auditoría.

**Entregable:** Sistema que consolida solicitudes de los tres canales sin pérdida ante backpressure.

<details>
<summary>Pistas de conocimiento</summary>

- Evalúa cómo manejar la backpressure de forma eficiente.
- Considera mecanismos para asegurar que todas las solicitudes se persistan y se envíen al sistema de auditoría.

</details>

### Fase 3: Recuperación Automática

**Objetivo:** Implementar recuperación automática ante caída del consumidor downstream sin reprocesar solicitudes emitidas.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- El sistema debe recuperarse automáticamente ante caída del consumidor downstream.
- Evita reprocesar solicitudes que ya han sido emitidas.
- Asegura que el sistema continúe operando sin interrupciones.

**Entregable:** Sistema con recuperación automática ante caída del consumidor downstream.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en cómo detectar y manejar la caída del consumidor downstream.
- Considera estrategias para evitar reprocesar solicitudes ya emitidas.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es la programación reactiva y por qué se usa en este contexto?
- **paraQueSirve**: ¿Para qué sirve garantizar la idempotencia en el procesamiento de solicitudes?
- **comoSeUsa**: ¿Cómo se usa la programación reactiva para manejar backpressure en los canales de entrada?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar recuperación automática ante caída del consumidor downstream?
- **queDecisionesImplica**: ¿Qué decisiones implica el diseño del sistema para asegurar resiliencia, escalabilidad y confiabilidad?

## Criterios de Evaluacion

- Implementar un canal de entrada que acepte y persista solicitudes con garantía de idempotencia.
- Integrar los tres canales de entrada sin pérdida de datos ante backpressure.
- Implementar recuperación automática ante caída del consumidor downstream sin reprocesar solicitudes emitidas.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
