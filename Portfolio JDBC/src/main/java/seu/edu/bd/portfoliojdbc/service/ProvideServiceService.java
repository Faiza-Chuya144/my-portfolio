package seu.edu.bd.portfoliojdbc.service;

import org.springframework.stereotype.Service;
import seu.edu.bd.portfoliojdbc.model.ProvidedService;
import seu.edu.bd.portfoliojdbc.repository.ServiceRepository;

@Service
public class ProvideServiceService {

    private final ServiceRepository serviceRepository;

    public ProvideServiceService(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public ProvidedService create(ProvidedService providedService) {
        return serviceRepository.save(providedService);
    }
}