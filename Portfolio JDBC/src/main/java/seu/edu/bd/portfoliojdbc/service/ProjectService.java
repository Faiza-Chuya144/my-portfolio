package seu.edu.bd.portfoliojdbc.service;

import org.springframework.stereotype.Service;
import seu.edu.bd.portfoliojdbc.model.Project;
import seu.edu.bd.portfoliojdbc.repository.ProjectRepository;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public Project create(Project project) {
        return projectRepository.save(project);
    }
}