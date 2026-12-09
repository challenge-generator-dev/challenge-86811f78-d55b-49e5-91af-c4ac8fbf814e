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