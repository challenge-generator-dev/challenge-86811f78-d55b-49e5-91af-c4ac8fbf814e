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