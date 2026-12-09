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