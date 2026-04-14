package gn.kofi.gestionMaternelle.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import gn.kofi.gestionMaternelle.entities.Enfant;
import gn.kofi.gestionMaternelle.repository.EnfantRepository;

@Service
public class EnfantService {

    private final EnfantRepository repository;

    public EnfantService(EnfantRepository repository) {
        this.repository = repository;
    }

    public List<Enfant> findAll() {
        return repository.findAll();
    }

    public Optional<Enfant> findById(Long id) {
        return repository.findById(id);
    }

    public List<Enfant> findByMereId(Long patientId) {
        return repository.findByMereId(patientId);
    }

    public Enfant save(Enfant enfant) {
        return repository.save(enfant);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
