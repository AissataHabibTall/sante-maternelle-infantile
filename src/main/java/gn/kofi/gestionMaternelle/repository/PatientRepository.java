package gn.kofi.gestionMaternelle.repository;

import gn.kofi.gestionMaternelle.entities.Patient;
import gn.kofi.gestionMaternelle.entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Trouver par relation directe
    Patient findByUtilisateur(Utilisateur utilisateur);

    // Trouver par email de l'utilisateur
    @Query("SELECT p FROM Patient p WHERE p.utilisateur.email = :email")
    Patient findByUtilisateurEmail(@Param("email") String email);
}
