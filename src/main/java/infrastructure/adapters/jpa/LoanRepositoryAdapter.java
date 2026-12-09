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