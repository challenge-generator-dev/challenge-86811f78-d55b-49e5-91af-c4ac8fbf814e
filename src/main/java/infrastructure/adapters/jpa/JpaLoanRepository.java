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