package gn.kofi.gestionMaternelle.service;

import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.enums.Role;
import gn.kofi.gestionMaternelle.repository.UtilisateurRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtilisateurService {

    private final UtilisateurRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UtilisateurService(UtilisateurRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Utilisateur> findAll() {
        return repository.findAll();
    }

    public Optional<Utilisateur> findById(Long id) {
        return repository.findById(id);
    }

    public Optional<Utilisateur> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    public Utilisateur save(Utilisateur utilisateur) {
        // ✅ On encode le mot de passe seulement s'il n’est pas déjà encodé
        if (utilisateur.getMotDePasse() != null && !utilisateur.getMotDePasse().startsWith("$2a$")) {
            utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
        }
        return repository.save(utilisateur);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Utilisateur> findByRole(Role role) {
        return repository.findByRole(role);
    }
}
