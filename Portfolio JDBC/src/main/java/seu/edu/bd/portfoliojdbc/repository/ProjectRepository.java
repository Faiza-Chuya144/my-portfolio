package seu.edu.bd.portfoliojdbc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import seu.edu.bd.portfoliojdbc.model.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, String> {
}