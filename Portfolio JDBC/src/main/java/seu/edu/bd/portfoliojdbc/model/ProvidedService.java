package seu.edu.bd.portfoliojdbc.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ProvidedService {
    @Id
    private String serviceName; // Using serviceName as the primary key
    private String serviceDescription;

    public ProvidedService() {
    }

    public ProvidedService(String serviceName, String serviceDescription) {
        this.serviceName = serviceName;
        this.serviceDescription = serviceDescription;
    }

    // Getters and Setters
    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getServiceDescription() {
        return serviceDescription;
    }

    public void setServiceDescription(String serviceDescription) {
        this.serviceDescription = serviceDescription;
    }
}