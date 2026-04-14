package gn.kofi.gestionMaternelle.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import gn.kofi.gestionMaternelle.entities.Accouchement;
import gn.kofi.gestionMaternelle.repository.AccouchementRepository;

@Service
public class AccouchementService {

    private final AccouchementRepository repository;

    public AccouchementService(AccouchementRepository repository) {
        this.repository = repository;
    }

    public List<Accouchement> findAll() {
        return repository.findAll();
    }

    public Optional<Accouchement> findById(Long id) {
        return repository.findById(id);
    }

    public List<Accouchement> findByPatientId(Long patientId) {
        return repository.findByPatientId(patientId);
    }

    public Accouchement save(Accouchement accouchement) {
        return repository.save(accouchement);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
