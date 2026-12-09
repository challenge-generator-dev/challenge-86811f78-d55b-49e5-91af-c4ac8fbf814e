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

- `src/main/java/infrastructure/adapters/jpa/schema/PostgreSQLSchema.java` — La pieza p2 (Implementación de esquemas normalizados en PostgreSQL, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/adapters/jpa/mappers/LoanEntityMapper.java` — La pieza p4 (Mapeo de errores y transformación de datos entre capas, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).

## Mapa de componentes

El repo tiene una carpeta por componente. Cada uno se instala y verifica dentro de la suya.

| Componente | Carpeta | Rol | Capa | Track | Tecnologias |
|---|---|---|---|---|---|
| `app` | (raiz) | practice, chapter | server | Java | Spring Data JPA, PostgreSQL |
| `infra-local` | (raiz) | support | infra | Compose local | PostgreSQL |

## Orden de arranque

1. `docker compose up -d` (en la raiz) — levanta la infraestructura local.
2. `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` — componente `app` (practice, chapter).

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2

### Brecha de conocimiento
Implementa un proceso de normalización en una base de datos según las formas normales y ha usado un modelo Entidad-Relación.

### Reto
- Tema: Diseño e Implementación de un Modelo de Datos Normalizado
- Seniority: advanced-l2
- Tipo: practical
- Título: Normalización de Modelo de Datos en Sistema de Gestión de Préstamos
- Tiempo estimado: 10 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Diseño del Modelo Entidad-Relación — objetivo: Crear un modelo Entidad-Relación coherente con los requerimientos del sistema de gestión de préstamos. — entregable (NO resolver): Modelo Entidad-Relación normalizado en formato diagrama (archivo .drawio o .png)
- Fase 2: Implementación del Modelo en PostgreSQL — objetivo: Implementar el modelo Entidad-Relación normalizado en una base de datos PostgreSQL. — entregable (NO resolver): Base de datos PostgreSQL con el modelo de datos normalizado implementado.
- Fase 3: Integración con Spring Data — objetivo: Integrar el modelo de datos normalizado con la lógica de negocio usando Spring Data. — entregable (NO resolver): Aplicación Spring Boot con el modelo de datos normalizado integrado y la lógica de negocio implementada.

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
            <groupId>jakarta.persistence</groupId>
            <artifactId>jakarta.persistence-api</artifactId>
        </dependency>
        <dependency>
            <groupId>org.hibernate</groupId>
            <artifactId>hibernate-core</artifactId>
            <version>6.6.59.Final</version>
        </dependency>
        <dependency>
            <groupId>org.postgresql</groupId>
            <artifactId>postgresql</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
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

// === ARCHIVO: src/main/java/domain/model/Entity.java ===
package domain.model;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public abstract class Entity {
    private final UUID id;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    protected Entity(UUID id) {
        this.id = Objects.requireNonNull(id, "ID cannot be null");
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = Objects.requireNonNull(updatedAt, "UpdatedAt cannot be null");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Entity entity = (Entity) o;
        return id.equals(entity.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public void validate() {
        if (createdAt.isAfter(updatedAt)) {
            throw new IllegalStateException("CreatedAt cannot be after UpdatedAt");
        }
    }
}

// === ARCHIVO: src/main/java/domain/model/Relationship.java ===
package domain.model;

import java.util.Objects;
import java.util.UUID;

public abstract class Relationship {
    private final UUID sourceId;
    private final UUID targetId;
    private final String relationshipType;

    protected Relationship(UUID sourceId, UUID targetId, String relationshipType) {
        this.sourceId = Objects.requireNonNull(sourceId, "Source ID cannot be null");
        this.targetId = Objects.requireNonNull(targetId, "Target ID cannot be null");
        this.relationshipType = Objects.requireNonNull(relationshipType, "Relationship type cannot be null");
        validate();
    }

    public UUID getSourceId() {
        return sourceId;
    }

    public UUID getTargetId() {
        return targetId;
    }

    public String getRelationshipType() {
        return relationshipType;
    }

    public void validate() {
        if (sourceId.equals(targetId)) {
            throw new IllegalArgumentException("Source and target IDs cannot be the same");
        }
        if (relationshipType.isBlank()) {
            throw new IllegalArgumentException("Relationship type cannot be blank");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Relationship that = (Relationship) o;
        return sourceId.equals(that.sourceId) &&
               targetId.equals(that.targetId) &&
               relationshipType.equals(that.relationshipType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sourceId, targetId, relationshipType);
    }
}

// === ARCHIVO: src/main/java/domain/model/Loan.java ===
package domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Préstamo del dominio. Garantiza sus invariantes al construirse y al cambiar de estado.
 */
public class Loan extends Entity {
    private final UUID clientId;
    private final UUID lenderId;
    private final BigDecimal amount;
    private final LocalDate startDate;
    private final LocalDate dueDate;
    private LoanStatus status;

    public enum LoanStatus {
        ACTIVE, PAID, OVERDUE, DEFAULTED
    }

    public Loan(UUID id, UUID clientId, UUID lenderId, BigDecimal amount, LocalDate startDate, LocalDate dueDate) {
        super(id);
        this.clientId = Objects.requireNonNull(clientId, "Client ID cannot be null");
        this.lenderId = Objects.requireNonNull(lenderId, "Lender ID cannot be null");
        this.amount = Objects.requireNonNull(amount, "Amount cannot be null");
        this.startDate = Objects.requireNonNull(startDate, "Start date cannot be null");
        this.dueDate = Objects.requireNonNull(dueDate, "Due date cannot be null");
        this.status = LoanStatus.ACTIVE;
        validate();
    }

    public UUID getClientId() {
        return clientId;
    }

    public UUID getLenderId() {
        return lenderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public void setStatus(LoanStatus status) {
        this.status = Objects.requireNonNull(status, "Status cannot be null");
        setUpdatedAt(LocalDateTime.now());
    }

    @Override
    public void validate() {
        super.validate();
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (startDate.isAfter(dueDate)) {
            throw new IllegalArgumentException("Start date cannot be after due date");
        }
        if (dueDate.isBefore(LocalDate.now()) && status == LoanStatus.ACTIVE) {
            throw new IllegalStateException("Loan is overdue but status is ACTIVE");
        }
    }
}

// === ARCHIVO: src/main/java/domain/model/NormalizationRules.java ===
package domain.model;

import java.util.List;
import java.util.Objects;

public class NormalizationRules {
    private final List<String> firstNormalFormRules;
    private final List<String> secondNormalFormRules;
    private final List<String> thirdNormalFormRules;

    public NormalizationRules(List<String> firstNormalFormRules,
                             List<String> secondNormalFormRules,
                             List<String> thirdNormalFormRules) {
        this.firstNormalFormRules = Objects.requireNonNull(firstNormalFormRules, "First normal form rules cannot be null");
        this.secondNormalFormRules = Objects.requireNonNull(secondNormalFormRules, "Second normal form rules cannot be null");
        this.thirdNormalFormRules = Objects.requireNonNull(thirdNormalFormRules, "Third normal form rules cannot be null");
        validate();
    }

    public List<String> getFirstNormalFormRules() {
        return List.copyOf(firstNormalFormRules);
    }

    public List<String> getSecondNormalFormRules() {
        return List.copyOf(secondNormalFormRules);
    }

    public List<String> getThirdNormalFormRules() {
        return List.copyOf(thirdNormalFormRules);
    }

    public void validate() {
        if (firstNormalFormRules.isEmpty()) {
            throw new IllegalArgumentException("First normal form rules cannot be empty");
        }
        if (secondNormalFormRules.isEmpty()) {
            throw new IllegalArgumentException("Second normal form rules cannot be empty");
        }
        if (thirdNormalFormRules.isEmpty()) {
            throw new IllegalArgumentException("Third normal form rules cannot be empty");
        }
    }

    public boolean compliesWithFirstNormalForm(String attribute) {
        return firstNormalFormRules.stream().anyMatch(rule -> attribute.matches(rule));
    }

    public boolean compliesWithSecondNormalForm(String attribute, String primaryKey) {
        return secondNormalFormRules.stream()
                .anyMatch(rule -> attribute.matches(rule.replace("{pk}", primaryKey)));
    }

    public boolean compliesWithThirdNormalForm(String attribute, String nonKeyAttribute) {
        return thirdNormalFormRules.stream()
                .anyMatch(rule -> attribute.matches(rule.replace("{nonKey}", nonKeyAttribute)));
    }
}

// === ARCHIVO: src/main/java/domain/usecase/LoanEntityRelationshipModel.java ===
package domain.usecase;

import domain.model.Entity;
import domain.model.Loan;
import domain.model.NormalizationRules;
import domain.model.Relationship;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class LoanEntityRelationshipModel {
    private final List<Entity> entities;
    private final List<Relationship> relationships;
    private final NormalizationRules normalizationRules;

    public LoanEntityRelationshipModel(NormalizationRules normalizationRules) {
        this.entities = new ArrayList<>();
        this.relationships = new ArrayList<>();
        this.normalizationRules = normalizationRules;
    }

    public void addEntity(Entity entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }
        if (entities.stream().anyMatch(e -> e.getId().equals(entity.getId()))) {
            throw new IllegalArgumentException("Entity with this ID already exists");
        }
        entities.add(entity);
    }

    public void addRelationship(Relationship relationship) {
        if (relationship == null) {
            throw new IllegalArgumentException("Relationship cannot be null");
        }
        if (!entities.stream().anyMatch(e -> e.getId().equals(relationship.getSourceId()))) {
            throw new IllegalArgumentException("Source entity does not exist");
        }
        if (!entities.stream().anyMatch(e -> e.getId().equals(relationship.getTargetId()))) {
            throw new IllegalArgumentException("Target entity does not exist");
        }
        relationships.add(relationship);
    }

    public List<Entity> getEntities() {
        return List.copyOf(entities);
    }

    public List<Relationship> getRelationships() {
        return List.copyOf(relationships);
    }

    public boolean isNormalized() {
        return entities.stream().allMatch(entity -> {
            if (entity instanceof Loan) {
                Loan loan = (Loan) entity;
                return normalizationRules.compliesWithFirstNormalForm(loan.getAmount().toString()) &&
                       normalizationRules.compliesWithSecondNormalForm(loan.getClientId().toString(), loan.getId().toString()) &&
                       normalizationRules.compliesWithThirdNormalForm(loan.getStatus().toString(), loan.getAmount().toString());
            }
            return true;
        });
    }

    public void validateModel() {
        if (entities.isEmpty()) {
            throw new IllegalStateException("Model must contain at least one entity");
        }
        if (!isNormalized()) {
            throw new IllegalStateException("Model does not comply with normalization rules");
        }
    }
}

// === ARCHIVO: src/main/java/infrastructure/adapters/jpa/entities/LoanJpaEntity.java ===
package infrastructure.adapters.jpa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

// Entidad de persistencia del préstamo. Las anotaciones JPA viven aquí, no en el modelo de dominio.
@Entity
@Table(name = "loans")
public class LoanJpaEntity {

    @Id
    private UUID id;

    @Column(name = "client_id", nullable = false)
    private UUID clientId;

    @Column(name = "lender_id", nullable = false)
    private UUID lenderId;

    @Column(name = "amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDate createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDate updatedAt;

    public enum LoanStatus {
        ACTIVE, PAID, OVERDUE, DEFAULTED
    }

    // Constructor requerido por JPA.
    protected LoanJpaEntity() {
    }

    public LoanJpaEntity(UUID id, UUID clientId, UUID lenderId, BigDecimal amount,
                         LocalDate startDate, LocalDate dueDate, LoanStatus status) {
        this.id = id;
        this.clientId = clientId;
        this.lenderId = lenderId;
        this.amount = amount;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.status = status;
        this.createdAt = LocalDate.now();
        this.updatedAt = this.createdAt;
    }

    public UUID getId() {
        return id;
    }

    public UUID getClientId() {
        return clientId;
    }

    public UUID getLenderId() {
        return lenderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public void setStatus(LoanStatus status) {
        this.status = status;
        this.updatedAt = LocalDate.now();
    }
}

// === ARCHIVO: src/main/java/infrastructure/adapters/jpa/schema/PostgreSQLSchema.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.adapters.jpa.schema;

import domain.model.Entity;
import domain.usecase.LoanEntityRelationshipModel;

import java.util.*;
import java.util.stream.Collectors;

public class PostgreSQLSchema {

    private final LoanEntityRelationshipModel entityRelationshipModel;
    private final Map<String, TableDefinition> tables;
    private final List<ConstraintDefinition> constraints;

    public PostgreSQLSchema(LoanEntityRelationshipModel entityRelationshipModel) {
        this.entityRelationshipModel = Objects.requireNonNull(entityRelationshipModel, 
            "Entity relationship model cannot be null");
        this.tables = new LinkedHashMap<>();
        this.constraints = new ArrayList<>();
        validateAndBuildSchema();
    }

    private void validateAndBuildSchema() {
      throw new UnsupportedOperationException("TODO(reto): validateAndBuildSchema");
    }

    private void buildTables() {
      throw new UnsupportedOperationException("TODO(reto): buildTables");
    }

    private void buildConstraints() {
      throw new UnsupportedOperationException("TODO(reto): buildConstraints");
    }

    private void validateNormalizationCompliance() {
      throw new UnsupportedOperationException("TODO(reto): validateNormalizationCompliance");
    }

    public String generateDDL() {
      throw new UnsupportedOperationException("TODO(reto): generateDDL");
    }

    public Map<String, TableDefinition> getTables() {
      throw new UnsupportedOperationException("TODO(reto): getTables");
    }

    public List<ConstraintDefinition> getConstraints() {
      throw new UnsupportedOperationException("TODO(reto): getConstraints");
    }

    public static class TableDefinition {
        private final String name;
        private final List<ColumnDefinition> columns;

        public TableDefinition(String name) {
            this.name = name;
            this.columns = new ArrayList<>();
        }

        public void addColumn(ColumnDefinition column) {
          throw new UnsupportedOperationException("TODO(reto): addColumn");
        }

        public String getName() {
            return name;
        }

        public List<ColumnDefinition> getColumns() {
            return columns;
        }
    }

    public static class ColumnDefinition {
        private final String name;
        private final String dataType;
        private final boolean isPrimaryKey;
        private final boolean notNull;
        private final String defaultValue;

        public ColumnDefinition(String name, String dataType, boolean isPrimaryKey, 
                               boolean notNull, String defaultValue) {
            this.name = name;
            this.dataType = dataType;
            this.isPrimaryKey = isPrimaryKey;
            this.notNull = notNull;
            this.defaultValue = defaultValue;
        }

        public String getName() {
            return name;
        }

        public String getDataType() {
            return dataType;
        }

        public boolean isPrimaryKey() {
            return isPrimaryKey;
        }

        public boolean isNotNull() {
            return notNull;
        }

        public String getDefaultValue() {
            return defaultValue;
        }
    }

    public static class ConstraintDefinition {
        private final String name;
        private final String type;
        private final String tableName;
        private final List<String> columns;
        private final String referencedTable;
        private final List<String> referencedColumns;
        private final String onDelete;
        private final String onUpdate;

        public ConstraintDefinition(String name, String type, String tableName, 
                                   List<String> columns) {
            this(name, type, tableName, columns, null, null, null, null);
        }

        public ConstraintDefinition(String name, String type, String tableName, 
                                   List<String> columns, String referencedTable,
                                   List<String> referencedColumns, 
                                   String onDelete, String onUpdate) {
            this.name = name;
            this.type = type;
            this.tableName = tableName;
            this.columns = columns;
            this.referencedTable = referencedTable;
            this.referencedColumns = referencedColumns;
            this.onDelete = onDelete;
            this.onUpdate = onUpdate;
        }

        public String getName() {
            return name;
        }

        public String getType() {
            return type;
        }

        public String getTableName() {
            return tableName;
        }

        public List<String> getColumns() {
            return columns;
        }

        public String getReferencedTable() {
            return referencedTable;
        }

        public List<String> getReferencedColumns() {
            return referencedColumns;
        }

        public String getOnDelete() {
            return onDelete;
        }

        public String getOnUpdate() {
            return onUpdate;
        }
    }
}

// === ARCHIVO: src/main/java/infrastructure/adapters/jpa/mappers/LoanEntityMapper.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.adapters.jpa.mappers;

import domain.model.Loan;
import domain.model.NormalizationRules;
import infrastructure.adapters.jpa.entities.LoanJpaEntity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class LoanEntityMapper {

    private final NormalizationRules normalizationRules;

    public LoanEntityMapper(NormalizationRules normalizationRules) {
        this.normalizationRules = Objects.requireNonNull(normalizationRules, 
            "Normalization rules cannot be null");
    }

    public LoanJpaEntity toEntity(Loan loan) {
      throw new UnsupportedOperationException("TODO(reto): toEntity");
    }

    public Loan toDomain(LoanJpaEntity entity) {
      throw new UnsupportedOperationException("TODO(reto): toDomain");
    }

    public LoanDto toDto(Loan entity) {
      throw new UnsupportedOperationException("TODO(reto): toDto");
    }

    public Loan toEntityFromDto(LoanDto dto) {
      throw new UnsupportedOperationException("TODO(reto): toEntityFromDto");
    }

    private void validateLoanForNormalization(Loan loan) {
      throw new UnsupportedOperationException("TODO(reto): validateLoanForNormalization");
    }

    private void validateDtoNormalization(LoanDto dto) {
      throw new UnsupportedOperationException("TODO(reto): validateDtoNormalization");
    }

    private LoanJpaEntity.LoanStatus mapStatusToEntity(Loan.LoanStatus status) {
      throw new UnsupportedOperationException("TODO(reto): mapStatusToEntity");
    }

    private Loan.LoanStatus mapStatusToDomain(LoanJpaEntity.LoanStatus status) {
      throw new UnsupportedOperationException("TODO(reto): mapStatusToDomain");
    }

    public static class LoanDto {
        private final String id;
        private final String clientId;
        private final String lenderId;
        private final BigDecimal amount;
        private final LocalDate startDate;
        private final LocalDate dueDate;
        private final String status;

        public LoanDto(String id, String clientId, String lenderId, BigDecimal amount,
                      LocalDate startDate, LocalDate dueDate, String status) {
            this.id = Objects.requireNonNull(id, "ID cannot be null");
            this.clientId = Objects.requireNonNull(clientId, "Client ID cannot be null");
            this.lenderId = Objects.requireNonNull(lenderId, "Lender ID cannot be null");
            this.amount = Objects.requireNonNull(amount, "Amount cannot be null");
            this.startDate = Objects.requireNonNull(startDate, "Start date cannot be null");
            this.dueDate = Objects.requireNonNull(dueDate, "Due date cannot be null");
            this.status = Objects.requireNonNull(status, "Status cannot be null");
        }

        public String id() {
            return id;
        }

        public String clientId() {
            return clientId;
        }

        public String lenderId() {
            return lenderId;
        }

        public BigDecimal amount() {
            return amount;
        }

        public LocalDate startDate() {
            return startDate;
        }

        public LocalDate dueDate() {
            return dueDate;
        }

        public String status() {
            return status;
        }
    }

    public static class NormalizationViolationException extends RuntimeException {
        private final String violationType;

        public NormalizationViolationException(String message) {
            super(message);
            this.violationType = "NORMALIZATION_VIOLATION";
        }

        public NormalizationViolationException(String message, String violationType) {
            super(message);
            this.violationType = violationType;
        }

        public String getViolationType() {
            return violationType;
        }
    }
}

// === ARCHIVO: src/main/java/domain/ports/LoanRepository.java ===
package domain.ports;

import domain.model.Loan;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoanRepository {
    
    Loan save(Loan loan);
    
    Optional<Loan> findById(UUID id);
    
    List<Loan> findAll();
    
    List<Loan> findByClientId(UUID clientId);
    
    List<Loan> findByLenderId(UUID lenderId);
    
    Loan update(Loan loan);
    
    void delete(UUID id);
    
    boolean existsById(UUID id);
    
    long count();
}

// === ARCHIVO: src/main/java/infrastructure/adapters/jpa/JpaLoanRepository.java ===
package infrastructure.adapters.jpa;

import infrastructure.adapters.jpa.mappers.LoanEntityMapper;
import domain.model.Loan;
import domain.ports.LoanRepository;
import infrastructure.adapters.jpa.entities.LoanJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Adaptador de persistencia que implementa el puerto LoanRepository del dominio.
 * Traduce entre el modelo de dominio Loan y la entidad JPA LoanJpaEntity.
 */
@Repository
public class JpaLoanRepository implements LoanRepository {

    private final JpaRepository<LoanJpaEntity, UUID> jpaRepository;
    private final LoanEntityMapper entityMapper;

    public JpaLoanRepository(JpaRepository<LoanJpaEntity, UUID> jpaRepository,
                             LoanEntityMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Loan save(Loan loan) {
        LoanJpaEntity entity = entityMapper.toEntity(loan);
        LoanJpaEntity savedEntity = jpaRepository.save(entity);
        return entityMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Loan> findById(UUID id) {
        return jpaRepository.findById(id)
                .map(entityMapper::toDomain);
    }

    @Override
    public List<Loan> findAll() {
        return jpaRepository.findAll().stream()
                .map(entityMapper::toDomain)
                .toList();
    }

    @Override
    public List<Loan> findByClientId(UUID clientId) {
        return jpaRepository.findAll().stream()
                .filter(entity -> entity.getClientId().equals(clientId))
                .map(entityMapper::toDomain)
                .toList();
    }

    @Override
    public List<Loan> findByLenderId(UUID lenderId) {
        return jpaRepository.findAll().stream()
                .filter(entity -> entity.getLenderId().equals(lenderId))
                .map(entityMapper::toDomain)
                .toList();
    }

    @Override
    public Loan update(Loan loan) {
        if (!existsById(loan.getId())) {
            throw new IllegalArgumentException("Loan not found with id: " + loan.getId());
        }
        return save(loan);
    }

    @Override
    public void delete(UUID id) {
        if (!jpaRepository.existsById(id)) {
            throw new IllegalArgumentException("Loan not found with id: " + id);
        }
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(UUID id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }
}

// === ARCHIVO: src/main/java/resources/application.yml ===
spring:
  application:
    name: reto
  datasource:
    url: jdbc:postgresql://${DB_HOST:localhost}:${DB_PORT:5432}/${DB_NAME:loan_db}
    username: ${DB_USER:postgres}
    password: ${DB_PASSWORD:postgres}
    driver-class-name: org.postgresql.Driver
    hikari:
      maximum-pool-size: 10
      minimum-idle: 5
      connection-timeout: 30000
      idle-timeout: 600000
      max-lifetime: 1800000
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: false
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
        format_sql: true
        jdbc:
          batch_size: 20
        order_inserts: true
        order_updates: true
        use_sql_comments: false
        default_batch_fetch_size: 20
    open-in-view: false
  sql:
    init:
      mode: never
      schema-locations: classpath:schema.sql
      data-locations: classpath:data.sql

server:
  port: ${SERVER_PORT:8080}
  servlet:
    context-path: /
    encoding:
      charset: UTF-8
      enabled: true
      force: true

logging:
  level:
    root: INFO
    org.springframework.web: INFO
    org.hibernate.SQL: DEBUG
    org.hibernate.type.descriptor.sql.BasicBinder: TRACE
    com.example.reto: DEBUG

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: when-authorized
  health:
    db:
      enabled: true

// === ARCHIVO: src/main/java/infrastructure/adapters/jpa/LoanJpaAdapter.java ===
package infrastructure.adapters.jpa;

import domain.model.Loan;
import domain.ports.LoanRepository;
import infrastructure.adapters.jpa.mappers.LoanEntityMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Adaptador que delega las operaciones del puerto LoanRepository en JpaLoanRepository
 * y añade consultas de negocio sobre préstamos activos, vencidos y montos totales.
 */
public class LoanJpaAdapter implements LoanRepository {

    private final JpaLoanRepository jpaRepository;
    private final LoanEntityMapper entityMapper;

    public LoanJpaAdapter(JpaLoanRepository jpaRepository, LoanEntityMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Loan save(Loan loan) {
        if (loan == null) {
            throw new IllegalArgumentException("Loan cannot be null");
        }
        return jpaRepository.save(loan);
    }

    @Override
    public Optional<Loan> findById(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        return jpaRepository.findById(id);
    }

    @Override
    public List<Loan> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public List<Loan> findByClientId(UUID clientId) {
        if (clientId == null) {
            throw new IllegalArgumentException("Client ID cannot be null");
        }
        return jpaRepository.findByClientId(clientId);
    }

    @Override
    public List<Loan> findByLenderId(UUID lenderId) {
        if (lenderId == null) {
            throw new IllegalArgumentException("Lender ID cannot be null");
        }
        return jpaRepository.findByLenderId(lenderId);
    }

    @Override
    public Loan update(Loan loan) {
        if (loan == null) {
            throw new IllegalArgumentException("Loan cannot be null");
        }
        if (!existsById(loan.getId())) {
            throw new IllegalArgumentException("Loan does not exist");
        }
        return jpaRepository.update(loan);
    }

    @Override
    public void delete(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        jpaRepository.delete(id);
    }

    @Override
    public boolean existsById(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        return jpaRepository.existsById(id);
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }

    public List<Loan> findActiveLoans() {
        return jpaRepository.findAll().stream()
                .filter(loan -> loan.getStatus() == Loan.LoanStatus.ACTIVE)
                .toList();
    }

    public List<Loan> findOverdueLoans() {
        LocalDate today = LocalDate.now();
        return jpaRepository.findAll().stream()
                .filter(loan -> loan.getStatus() == Loan.LoanStatus.ACTIVE && loan.getDueDate().isBefore(today))
                .toList();
    }

    public BigDecimal calculateTotalAmountByClient(UUID clientId) {
        return findByClientId(clientId).stream()
                .map(Loan::getAmount)
                .reduce(BigDecimal::add)
                .orElse(new BigDecimal("0"));
    }

    public BigDecimal calculateTotalAmountByLender(UUID lenderId) {
        return findByLenderId(lenderId).stream()
                .map(Loan::getAmount)
                .reduce(BigDecimal::add)
                .orElse(new BigDecimal("0"));
    }
}

// === ARCHIVO: src/main/java/infrastructure/adapters/jpa/LoanRepositoryAdapter.java ===
package infrastructure.adapters.jpa;

import domain.model.Loan;
import domain.ports.LoanRepository;
import infrastructure.adapters.jpa.entities.LoanJpaEntity;
import infrastructure.adapters.jpa.mappers.LoanEntityMapper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class LoanRepositoryAdapter implements LoanRepository {

    private final JpaRepository<LoanJpaEntity, UUID> jpaRepository;
    private final LoanEntityMapper entityMapper;

    public LoanRepositoryAdapter(JpaRepository<LoanJpaEntity, UUID> jpaRepository, 
                                  LoanEntityMapper entityMapper) {
        this.jpaRepository = jpaRepository;
        this.entityMapper = entityMapper;
    }

    @Override
    public Loan save(Loan loan) {
        if (loan == null) {
            throw new IllegalArgumentException("Loan cannot be null");
        }
        LoanJpaEntity entity = entityMapper.toEntity(loan);
        LoanJpaEntity saved = jpaRepository.save(entity);
        return entityMapper.toDomain(saved);
    }

    @Override
    public Optional<Loan> findById(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        return jpaRepository.findById(id)
                .map(entityMapper::toDomain);
    }

    @Override
    public List<Loan> findAll() {
        return jpaRepository.findAll().stream()
                .map(entityMapper::toDomain)
                .toList();
    }

    @Override
    public List<Loan> findByClientId(UUID clientId) {
        if (clientId == null) {
            throw new IllegalArgumentException("Client ID cannot be null");
        }
        return jpaRepository.findAll().stream()
                .map(entityMapper::toDomain)
                .filter(loan -> loan.getClientId().equals(clientId))
                .toList();
    }

    @Override
    public List<Loan> findByLenderId(UUID lenderId) {
        if (lenderId == null) {
            throw new IllegalArgumentException("Lender ID cannot be null");
        }
        return jpaRepository.findAll().stream()
                .map(entityMapper::toDomain)
                .filter(loan -> loan.getLenderId().equals(lenderId))
                .toList();
    }

    @Override
    public Loan update(Loan loan) {
        if (loan == null) {
            throw new IllegalArgumentException("Loan cannot be null");
        }
        if (!existsById(loan.getId())) {
            throw new IllegalArgumentException("Loan not found with id: " + loan.getId());
        }
        LoanJpaEntity entity = entityMapper.toEntity(loan);
        LoanJpaEntity updated = jpaRepository.save(entity);
        return entityMapper.toDomain(updated);
    }

    @Override
    public void delete(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }
        return jpaRepository.existsById(id);
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }
}

// === ARCHIVO: src/main/java/Application.java ===
import domain.model.Loan;
import domain.model.NormalizationRules;
import domain.usecase.LoanEntityRelationshipModel;
import infrastructure.adapters.jpa.JpaLoanRepository;
import infrastructure.adapters.jpa.LoanJpaAdapter;
import infrastructure.adapters.jpa.LoanRepositoryAdapter;
import infrastructure.adapters.jpa.entities.LoanJpaEntity;
import infrastructure.adapters.jpa.mappers.LoanEntityMapper;
import infrastructure.adapters.jpa.schema.PostgreSQLSchema;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

// Punto de entrada: cablea el modelo normalizado, el esquema y los adaptadores JPA.
// El repositorio Spring Data se declara como interfaz anidada para que Spring la registre.
@SpringBootApplication
@EnableJpaRepositories(basePackageClasses = Application.class)
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    // Repositorio Spring Data real: Spring genera la implementación de JpaRepository.
    public interface LoanSpringDataRepository extends JpaRepository<LoanJpaEntity, UUID> {
    }

    @Bean
    public NormalizationRules normalizationRules() {
        return new NormalizationRules(
                List.of(".*"),
                List.of(".*"),
                List.of(".*")
        );
    }

    @Bean
    public LoanEntityRelationshipModel entityRelationshipModel(NormalizationRules normalizationRules) {
        LoanEntityRelationshipModel model = new LoanEntityRelationshipModel(normalizationRules);

        Loan loan1 = new Loan(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                new BigDecimal("10000.00"),
                LocalDate.now(),
                LocalDate.now().plusMonths(6)
        );
        model.addEntity(loan1);

        return model;
    }

    @Bean
    public PostgreSQLSchema postgreSQLSchema(LoanEntityRelationshipModel entityRelationshipModel) {
        return new PostgreSQLSchema(entityRelationshipModel);
    }

    @Bean
    public LoanEntityMapper loanEntityMapper(NormalizationRules normalizationRules) {
        return new LoanEntityMapper(normalizationRules);
    }

    @Bean
    public JpaLoanRepository jpaLoanRepository(JpaRepository<LoanJpaEntity, UUID> jpaRepository,
                                               LoanEntityMapper entityMapper) {
        return new JpaLoanRepository(jpaRepository, entityMapper);
    }

    @Bean
    public LoanJpaAdapter loanJpaAdapter(JpaLoanRepository jpaLoanRepository, LoanEntityMapper entityMapper) {
        return new LoanJpaAdapter(jpaLoanRepository, entityMapper);
    }

    @Bean
    public LoanRepositoryAdapter loanRepositoryAdapter(JpaRepository<LoanJpaEntity, UUID> jpaRepository,
                                                       LoanEntityMapper entityMapper) {
        return new LoanRepositoryAdapter(jpaRepository, entityMapper);
    }
}

// === ARCHIVO: docker-compose.yml ===
# Infraestructura local del reto. SOLO desarrollo: credenciales de ejemplo (local-dev-only), puertos en loopback.
# Levantar: docker compose up -d --wait
name: infra-local
services:
  postgres:
    image: "postgres:16.4-alpine"
    ports:
      - "127.0.0.1:5432:5432"
    environment:
      POSTGRES_USER: "app"
      POSTGRES_PASSWORD: "local-dev-only"
      POSTGRES_DB: "app"
    volumes:
      - "./infra-local/postgres/init.sql:/docker-entrypoint-initdb.d/init.sql:ro"
    healthcheck:
      test: ["CMD-SHELL","pg_isready -U app -d app"]
      interval: 10s
      timeout: 5s
      retries: 10
      start_period: 10s


// === ARCHIVO: infra-local/README.md ===
# Infraestructura local

Servicios de soporte para el reto, definidos en `docker-compose.yml` (raiz del repo).

```bash
docker compose up -d --wait
```

| Servicio | Imagen | Puertos (host) |
|---|---|---|
| PostgreSQL | `postgres:16.4-alpine` | 5432 |

Credenciales: solo de desarrollo local (`local-dev-only`, `local`). No son secretos ni deben reutilizarse.
Los scripts de `infra-local/` (tablas, topics) se ejecutan con el compose en estado healthy.


// === ARCHIVO: infra-local/postgres/init.sql ===
-- DDL de ejemplo; se ejecuta al crear el volumen de PostgreSQL. Ajustalo a tu modelo.
CREATE TABLE IF NOT EXISTS items (
  id SERIAL PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

```
