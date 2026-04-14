package gn.kofi.gestionMaternelle.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import gn.kofi.gestionMaternelle.entities.RendezVous;
import gn.kofi.gestionMaternelle.repository.RendezVousRepository;

@Service
public class RendezVousService {

    private final RendezVousRepository repository;

    public RendezVousService(RendezVousRepository repository) {
        this.repository = repository;
    }

    public List<RendezVous> findAll() {
        return repository.findAll();
    }

    public Optional<RendezVous> findById(Long id) {
        return repository.findById(id);
    }

    public List<RendezVous> findByPatientId(Long patientId) {
        return repository.findByPatientId(patientId);
    }

    public List<RendezVous> findByMedecinId(Long medecinId) {
        return repository.findByMedecinId(medecinId);
    }

    public RendezVous save(RendezVous rendezVous) {
        return repository.save(rendezVous);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
