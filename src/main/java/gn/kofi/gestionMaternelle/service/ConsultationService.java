package gn.kofi.gestionMaternelle.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import gn.kofi.gestionMaternelle.entities.Consultation;
import gn.kofi.gestionMaternelle.repository.ConsultationRepository;

@Service
public class ConsultationService {

    private final ConsultationRepository repository;

    public ConsultationService(ConsultationRepository repository) {
        this.repository = repository;
    }

    public List<Consultation> findAll() {
        return repository.findAll();
    }

    public Optional<Consultation> findById(Long id) {
        return repository.findById(id);
    }

    public List<Consultation> findByPatientId(Long patientId) {
        return repository.findByPatientId(patientId);
    }

    public Consultation save(Consultation consultation) {
        return repository.save(consultation);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
