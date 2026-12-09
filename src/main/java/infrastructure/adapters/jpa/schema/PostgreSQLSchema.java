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