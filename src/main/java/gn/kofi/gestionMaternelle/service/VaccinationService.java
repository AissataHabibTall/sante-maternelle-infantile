package gn.kofi.gestionMaternelle.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import gn.kofi.gestionMaternelle.entities.Vaccination;
import gn.kofi.gestionMaternelle.repository.VaccinationRepository;

@Service
public class VaccinationService {

    private final VaccinationRepository repository;

    public VaccinationService(VaccinationRepository repository) {
        this.repository = repository;
    }

    public List<Vaccination> findAll() {
        return repository.findAll();
    }

    public Optional<Vaccination> findById(Long id) {
        return repository.findById(id);
    }

    public List<Vaccination> findByEnfantId(Long enfantId) {
        return repository.findByEnfantId(enfantId);
    }

    public Vaccination save(Vaccination vaccination) {
        return repository.save(vaccination);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
