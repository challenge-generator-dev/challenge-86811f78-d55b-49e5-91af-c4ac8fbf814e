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