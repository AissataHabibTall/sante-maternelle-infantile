package gn.kofi.gestionMaternelle.service;

import gn.kofi.gestionMaternelle.entities.Patient;
import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    // === CRUD ===

    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    public Optional<Patient> findById(Long id) {
        return patientRepository.findById(id);
    }

    public Patient save(Patient patient) {
        return patientRepository.save(patient);
    }

    public void delete(Long id) {
        patientRepository.deleteById(id);
    }

    // === CRÉATION AUTOMATIQUE DU PATIENT LORS DE L'INSCRIPTION ===

    public Patient creerPatientPourUtilisateur(Utilisateur utilisateur) {

        Patient patient = new Patient();

        // Copier les champs essentiels depuis l'utilisateur
        patient.setNom(utilisateur.getNom());
        patient.setPrenom(utilisateur.getPrenom());
        patient.setEmail(utilisateur.getEmail());
        patient.setAdresse(utilisateur.getAdresse());
        patient.setTelephone(utilisateur.getTelephone());

        // Lien avec l'utilisateur (clé étrangère)
        patient.setUtilisateur(utilisateur);

        // Enregistrer le patient
        return patientRepository.save(patient);
    }
}
