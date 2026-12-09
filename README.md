# Normalización de Modelo de Datos en Sistema de Gestión de Préstamos

El sistema de gestión de préstamos de un banco requiere un modelo de datos normalizado para manejar información de clientes, préstamos y pagos. Debes diseñar un modelo Entidad-Relación y aplicar las formas normales para reducir redundancias y prevenir anomalías de inserción, actualización y eliminación. El sistema interactúa con clientes (ClienteA, ClienteB) y prestamistas internos (PrestamoInternoA, PrestamoInternoB). Los préstamos tienen atributos como monto, fecha de inicio y fecha de vencimiento. Los pagos tienen atributos como monto y fecha. El sistema debe manejar la normalización de estos datos.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Diseño e Implementación de un Modelo de Datos Normalizado |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 10 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Diseño del Modelo Entidad-Relación

**Objetivo:** Crear un modelo Entidad-Relación coherente con los requerimientos del sistema de gestión de préstamos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Diseñar el modelo Entidad-Relación en una herramienta de modelado (ej. draw.io, Lucidchart).
- Aplicar al menos la 3FN (Tercera Forma Normal) para eliminar redundancias y anomalías.
- Incluir entidades, atributos, relaciones y claves primarias/foráneas.
- Validar el modelo con los casos de aceptación definidos en la pieza p1.

**Entregable:** Modelo Entidad-Relación normalizado en formato diagrama (archivo .drawio o .png)

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda las formas normales y sus objetivos.
- Considera las relaciones entre entidades y cómo afectan la normalización.

</details>

### Fase 2: Implementación del Modelo en PostgreSQL

**Objetivo:** Implementar el modelo Entidad-Relación normalizado en una base de datos PostgreSQL.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Crea las tablas necesarias en PostgreSQL según el modelo Entidad-Relación.
- Aplica las restricciones y relaciones entre tablas para asegurar la normalización.

**Entregable:** Base de datos PostgreSQL con el modelo de datos normalizado implementado.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza las sentencias SQL adecuadas para crear tablas y aplicar restricciones.
- Verifica que las relaciones entre tablas reflejen el modelo Entidad-Relación.

</details>

### Fase 3: Integración con Spring Data

**Objetivo:** Integrar el modelo de datos normalizado con la lógica de negocio usando Spring Data.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Configura Spring Data para interactuar con la base de datos PostgreSQL.
- Crea los repositorios necesarios para manejar las entidades del modelo.
- Implementa la lógica de negocio para manejar préstamos y pagos.

**Entregable:** Aplicación Spring Boot con el modelo de datos normalizado integrado y la lógica de negocio implementada.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza las anotaciones de Spring Data para configurar los repositorios.
- Implementa los métodos necesarios en los repositorios para manejar las entidades.
- Prueba la integración con casos de prueba adecuados.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un modelo Entidad-Relación y por qué es importante en la normalización de datos?
- **paraQueSirve**: ¿Para qué sirve aplicar las formas normales en un modelo de datos?
- **comoSeUsa**: ¿Cómo se usa Spring Data para interactuar con una base de datos PostgreSQL?
- **erroresComunes**: ¿Cuáles son los errores comunes al normalizar un modelo de datos y cómo se pueden evitar?
- **queDecisionesImplica**: ¿Qué decisiones implica la integración de un modelo de datos normalizado con la lógica de negocio usando Spring Data?

## Criterios de Evaluacion

- Diseño de un modelo Entidad-Relación coherente con los requerimientos y normalizado adecuadamente.
- Implementación del modelo Entidad-Relación en una base de datos PostgreSQL.
- Integración del modelo de datos normalizado con la lógica de negocio usando Spring Data.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Diseño del Modelo Entidad-Relación | Diseño de modelos Entidad-Relación normalizados | — | El modelo Entidad-Relación está normalizado (al menos 3FN) y es coherente con los requerimientos del sistema de préstamos.; El modelo incluye entidades, atributos, relaciones y claves primarias/foráneas correctamente definidas.; El modelo previene anomalías de inserción, actualización y eliminación. | — | — |
| f2 — Implementación del Modelo en PostgreSQL | Implementación de esquemas normalizados en PostgreSQL | `src/main/java/infrastructure/adapters/jpa/schema/PostgreSQLSchema.java:postgresql_schema.loans` | La base de datos PostgreSQL implementa el modelo Entidad-Relación normalizado con tablas, claves primarias/foráneas y restricciones.; Las tablas cumplen con la 3FN y previenen anomalías de datos.; La implementación es consistente con el diagrama diseñado en la fase f1. | — | — |
| f3 — Integración con Spring Data | Integración de modelos normalizados con Spring Data JPA | — | La aplicación Spring Boot integra el modelo de datos normalizado mediante entidades JPA y repositorios Spring Data.; Las entidades JPA mapean correctamente las tablas PostgreSQL y sus relaciones.; La lógica de negocio interactúa con el modelo de datos sin violar las formas normales. | — | — |
| f3 — Integración con Spring Data | Mapeo de errores y transformación de datos entre capas | `src/main/java/infrastructure/adapters/jpa/mappers/LoanEntityMapper.java:LoanEntityMapper` | La aplicación Spring Boot integra el modelo de datos normalizado mediante entidades JPA y repositorios Spring Data.; Las entidades JPA mapean correctamente las tablas PostgreSQL y sus relaciones.; La lógica de negocio interactúa con el modelo de datos sin violar las formas normales. | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Diseñó un modelo Entidad‑Relación coherente con los requerimientos y normalizó las tablas de manera adecuada. Identificó entidades, atributos y relaciones, y aplicó las formas normales para reducir redundancias y prevenir anomalías de inserción, actualización y eliminación | sin ubicar | Verificada |

## Mapa de componentes

El repo tiene una carpeta por componente. Cada uno se instala y verifica dentro de la suya.

| Componente | Carpeta | Rol | Capa | Track | Tecnologias |
|---|---|---|---|---|---|
| `app` | (raiz) | practice, chapter | server | Java | Spring Data JPA, PostgreSQL |
| `infra-local` | (raiz) | support | infra | Compose local | PostgreSQL |

## Orden de arranque

1. `docker compose up -d` (en la raiz) — levanta la infraestructura local.
2. `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` — componente `app` (practice, chapter).

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
