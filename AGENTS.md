# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Normalización de Modelo de Datos en Sistema de Gestión de Préstamos**.

| | |
|---|---|
| Tema | Diseño e Implementación de un Modelo de Datos Normalizado |
| Nivel | advanced-l2 |
| Chapter | Backend |
| Especialidad | Java |
| Stack | Java / Spring Boot 3.5 |
| Patron arquitectonico | hexagonal/clean |
| Tiempo estimado | 10 horas |

## Mapa de componentes

El repo tiene una carpeta por componente. Cada uno se instala y verifica dentro de la suya.

| Componente | Carpeta | Rol | Capa | Track | Tecnologias |
|---|---|---|---|---|---|
| `app` | (raiz) | practice, chapter | server | Java | Spring Data JPA, PostgreSQL |
| `infra-local` | (raiz) | support | infra | Compose local | PostgreSQL |

## Orden de arranque

1. `docker compose up -d` (en la raiz) — levanta la infraestructura local.
2. `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` — componente `app` (practice, chapter).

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
- jakarta.persistence:jakarta.persistence-api
- org.hibernate:hibernate-core 6.6.59.Final
- org.postgresql:postgresql
- org.springframework.boot:spring-boot-starter-data-jpa
- org.springframework.boot:spring-boot-starter-validation

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Segui el orden de arranque del mapa de componentes (infraestructura local primero) y corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q` desde la raiz: mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Diseño del Modelo Entidad-Relación**: Modelo Entidad-Relación normalizado en formato diagrama (archivo .drawio o .png)
- **Fase 2 — Implementación del Modelo en PostgreSQL**: Base de datos PostgreSQL con el modelo de datos normalizado implementado.
- **Fase 3 — Integración con Spring Data**: Aplicación Spring Boot con el modelo de datos normalizado integrado y la lógica de negocio implementada.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/infrastructure/adapters/jpa/schema/PostgreSQLSchema.java` — La pieza p2 (Implementación de esquemas normalizados en PostgreSQL, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/adapters/jpa/mappers/LoanEntityMapper.java` — La pieza p4 (Mapeo de errores y transformación de datos entre capas, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Diseño del Modelo Entidad-Relación | Diseño de modelos Entidad-Relación normalizados | — | El modelo Entidad-Relación está normalizado (al menos 3FN) y es coherente con los requerimientos del sistema de préstamos.; El modelo incluye entidades, atributos, relaciones y claves primarias/foráneas correctamente definidas.; El modelo previene anomalías de inserción, actualización y eliminación. | — | — |
| f2 — Implementación del Modelo en PostgreSQL | Implementación de esquemas normalizados en PostgreSQL | `src/main/java/infrastructure/adapters/jpa/schema/PostgreSQLSchema.java:postgresql_schema.loans` | La base de datos PostgreSQL implementa el modelo Entidad-Relación normalizado con tablas, claves primarias/foráneas y restricciones.; Las tablas cumplen con la 3FN y previenen anomalías de datos.; La implementación es consistente con el diagrama diseñado en la fase f1. | — | — |
| f3 — Integración con Spring Data | Integración de modelos normalizados con Spring Data JPA | — | La aplicación Spring Boot integra el modelo de datos normalizado mediante entidades JPA y repositorios Spring Data.; Las entidades JPA mapean correctamente las tablas PostgreSQL y sus relaciones.; La lógica de negocio interactúa con el modelo de datos sin violar las formas normales. | — | — |
| f3 — Integración con Spring Data | Mapeo de errores y transformación de datos entre capas | `src/main/java/infrastructure/adapters/jpa/mappers/LoanEntityMapper.java:LoanEntityMapper` | La aplicación Spring Boot integra el modelo de datos normalizado mediante entidades JPA y repositorios Spring Data.; Las entidades JPA mapean correctamente las tablas PostgreSQL y sus relaciones.; La lógica de negocio interactúa con el modelo de datos sin violar las formas normales. | — | — |

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Diseñó un modelo Entidad‑Relación coherente con los requerimientos y normalizó las tablas de manera adecuada. Identificó entidades, atributos y relaciones, y aplicó las formas normales para reducir redundancias y prevenir anomalías de inserción, actualización y eliminación | sin ubicar | Verificada |

## Lo que falta y tenes que completar

No se detectaron huecos: estan los archivos declarados, el boilerplate del stack y ninguna referencia quedo colgando. Igual corre el comando de verificacion — que los archivos existan no garantiza que compilen.

### Presentes (18)

- `pom.xml`
- `src/main/java/domain/model/Entity.java`
- `src/main/java/domain/model/Relationship.java`
- `src/main/java/domain/model/Loan.java`
- `src/main/java/domain/model/NormalizationRules.java`
- `src/main/java/domain/usecase/LoanEntityRelationshipModel.java`
- `src/main/java/infrastructure/adapters/jpa/entities/LoanJpaEntity.java`
- `src/main/java/infrastructure/adapters/jpa/schema/PostgreSQLSchema.java`
- `src/main/java/infrastructure/adapters/jpa/mappers/LoanEntityMapper.java`
- `src/main/java/domain/ports/LoanRepository.java`
- `src/main/java/infrastructure/adapters/jpa/JpaLoanRepository.java`
- `src/main/java/resources/application.yml`
- `src/main/java/infrastructure/adapters/jpa/LoanJpaAdapter.java`
- `src/main/java/infrastructure/adapters/jpa/LoanRepositoryAdapter.java`
- `src/main/java/Application.java`
- `docker-compose.yml`
- `infra-local/README.md`
- `infra-local/postgres/init.sql`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/pragma/loanapp/domain/model` (ausente)
- `src/main/java/com/pragma/loanapp/domain/ports` (ausente)
- `src/main/java/com/pragma/loanapp/domain/usecase` (ausente)
- `src/main/java/com/pragma/loanapp/infrastructure/adapters/jpa` (ausente)
- `src/main/java/com/pragma/loanapp/infrastructure/adapters/jpa/entities` (ausente)
- `src/main/java/com/pragma/loanapp/infrastructure/adapters/jpa/mappers` (ausente)
- `src/main/java/com/pragma/loanapp/infrastructure/config` (ausente)
- `src/main/resources` (ausente)
- `src/test/java/com/pragma/loanapp` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- Cada componente vive en su carpeta: instala y compila dentro de ella, y no muevas archivos entre componentes.
- Respeta los contratos entre componentes (endpoints, topics) tal como estan declarados en el mapa de componentes.
- El patron es **hexagonal/clean**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2
- Brecha que el reto ataca: Implementa un proceso de normalización en una base de datos según las formas normales y ha usado un modelo Entidad-Relación.

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
