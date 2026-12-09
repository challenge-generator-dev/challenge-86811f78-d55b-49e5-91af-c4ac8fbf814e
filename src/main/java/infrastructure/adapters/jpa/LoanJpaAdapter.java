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