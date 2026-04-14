package gn.kofi.gestionMaternelle.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import gn.kofi.gestionMaternelle.entities.Notification;
import gn.kofi.gestionMaternelle.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public List<Notification> findAll() {
        return repository.findAll();
    }

    public Optional<Notification> findById(Long id) {
        return repository.findById(id);
    }

    public List<Notification> findByPatientId(Long patientId) {
        return repository.findByPatientId(patientId);
    }

    public List<Notification> findByEnfantId(Long enfantId) {
        return repository.findByEnfantId(enfantId);
    }

    public List<Notification> findNonLues() {
        return repository.findByLueFalse();
    }

    public Notification save(Notification notification) {
        return repository.save(notification);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
