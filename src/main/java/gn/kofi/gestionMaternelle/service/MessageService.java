package gn.kofi.gestionMaternelle.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import gn.kofi.gestionMaternelle.entities.Message;
import gn.kofi.gestionMaternelle.repository.MessageRepository;

@Service
public class MessageService {

    private final MessageRepository repository;

    public MessageService(MessageRepository repository) {
        this.repository = repository;
    }

    public List<Message> findAll() {
        return repository.findAll();
    }

    public Optional<Message> findById(Long id) {
        return repository.findById(id);
    }

    public List<Message> findByExpediteurId(Long expediteurId) {
        return repository.findByExpediteurId(expediteurId);
    }

    public List<Message> findByDestinataireId(Long destinataireId) {
        return repository.findByDestinataireId(destinataireId);
    }

    public List<Message> findNonLus(Long destinataireId) {
        return repository.findByDestinataireIdAndLuFalse(destinataireId);
    }

    public Message save(Message message) {
        return repository.save(message);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
