package domain.ports;

import domain.model.Loan;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoanRepository {
    
    Loan save(Loan loan);
    
    Optional<Loan> findById(UUID id);
    
    List<Loan> findAll();
    
    List<Loan> findByClientId(UUID clientId);
    
    List<Loan> findByLenderId(UUID lenderId);
    
    Loan update(Loan loan);
    
    void delete(UUID id);
    
    boolean existsById(UUID id);
    
    long count();
}