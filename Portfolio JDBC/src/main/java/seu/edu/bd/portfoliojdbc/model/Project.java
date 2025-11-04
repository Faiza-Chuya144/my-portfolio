package seu.edu.bd.portfoliojdbc.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Project {
    @Id
    private String projectName;
    private String projectDescription;
    private String projectTechnologies;
    private String projectLink;

    public Project() {
    }

    public Project(String projectName, String projectDescription, String projectTechnologies, String projectLink) {
        this.projectName = projectName;
        this.projectDescription = projectDescription;
        this.projectTechnologies = projectTechnologies;
        this.projectLink = projectLink;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getProjectDescription() {
        return projectDescription;
    }

    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }

    public String getProjectTechnologies() {
        return projectTechnologies;
    }

    public void setProjectTechnologies(String projectTechnologies) {
        this.projectTechnologies = projectTechnologies;
    }

    public String getProjectLink() {
        return projectLink;
    }

    public void setProjectLink(String projectLink) {
        this.projectLink = projectLink;
    }
}
