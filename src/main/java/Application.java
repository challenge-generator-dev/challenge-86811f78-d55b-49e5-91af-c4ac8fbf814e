import domain.model.Loan;
import domain.model.NormalizationRules;
import domain.usecase.LoanEntityRelationshipModel;
import infrastructure.adapters.jpa.JpaLoanRepository;
import infrastructure.adapters.jpa.LoanJpaAdapter;
import infrastructure.adapters.jpa.LoanRepositoryAdapter;
import infrastructure.adapters.jpa.entities.LoanJpaEntity;
import infrastructure.adapters.jpa.mappers.LoanEntityMapper;
import infrastructure.adapters.jpa.schema.PostgreSQLSchema;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

// Punto de entrada: cablea el modelo normalizado, el esquema y los adaptadores JPA.
// El repositorio Spring Data se declara como interfaz anidada para que Spring la registre.
@SpringBootApplication
@EnableJpaRepositories(basePackageClasses = Application.class)
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    // Repositorio Spring Data real: Spring genera la implementación de JpaRepository.
    public interface LoanSpringDataRepository extends JpaRepository<LoanJpaEntity, UUID> {
    }

    @Bean
    public NormalizationRules normalizationRules() {
        return new NormalizationRules(
                List.of(".*"),
                List.of(".*"),
                List.of(".*")
        );
    }

    @Bean
    public LoanEntityRelationshipModel entityRelationshipModel(NormalizationRules normalizationRules) {
        LoanEntityRelationshipModel model = new LoanEntityRelationshipModel(normalizationRules);

        Loan loan1 = new Loan(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                new BigDecimal("10000.00"),
                LocalDate.now(),
                LocalDate.now().plusMonths(6)
        );
        model.addEntity(loan1);

        return model;
    }

    @Bean
    public PostgreSQLSchema postgreSQLSchema(LoanEntityRelationshipModel entityRelationshipModel) {
        return new PostgreSQLSchema(entityRelationshipModel);
    }

    @Bean
    public LoanEntityMapper loanEntityMapper(NormalizationRules normalizationRules) {
        return new LoanEntityMapper(normalizationRules);
    }

    @Bean
    public JpaLoanRepository jpaLoanRepository(JpaRepository<LoanJpaEntity, UUID> jpaRepository,
                                               LoanEntityMapper entityMapper) {
        return new JpaLoanRepository(jpaRepository, entityMapper);
    }

    @Bean
    public LoanJpaAdapter loanJpaAdapter(JpaLoanRepository jpaLoanRepository, LoanEntityMapper entityMapper) {
        return new LoanJpaAdapter(jpaLoanRepository, entityMapper);
    }

    @Bean
    public LoanRepositoryAdapter loanRepositoryAdapter(JpaRepository<LoanJpaEntity, UUID> jpaRepository,
                                                       LoanEntityMapper entityMapper) {
        return new LoanRepositoryAdapter(jpaRepository, entityMapper);
    }
}