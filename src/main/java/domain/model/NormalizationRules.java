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