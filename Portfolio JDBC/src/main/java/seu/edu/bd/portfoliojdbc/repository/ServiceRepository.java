package seu.edu.bd.portfoliojdbc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import seu.edu.bd.portfoliojdbc.model.ProvidedService;

@Repository
public interface ServiceRepository extends JpaRepository<ProvidedService, String> {
}