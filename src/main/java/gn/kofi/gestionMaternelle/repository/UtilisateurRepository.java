package gn.kofi.gestionMaternelle.repository;

import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    Optional<Utilisateur> findByEmail(String email);
    List<Utilisateur> findByRole(Role role); // ✅ ajout nécessaire
    
 // Méthode pour récupérer tous les patients
    List<Utilisateur> findByRole(String role);
    
}