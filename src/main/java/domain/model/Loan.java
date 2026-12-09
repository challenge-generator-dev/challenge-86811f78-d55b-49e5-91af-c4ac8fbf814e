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