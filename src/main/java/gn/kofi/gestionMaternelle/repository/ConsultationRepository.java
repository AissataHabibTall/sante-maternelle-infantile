package gn.kofi.gestionMaternelle.repository;

import gn.kofi.gestionMaternelle.entities.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {

    // Récupérer toutes les consultations d'un patient par son ID
    List<Consultation> findByPatientId(Long patientId);

    // Récupérer toutes les consultations d'un médecin par son ID
    List<Consultation> findByMedecinId(Long medecinId);

    // Récupérer les consultations d'un patient avec un médecin spécifique (par ID)
    List<Consultation> findByPatientIdAndMedecinId(Long patientId, Long medecinId);

    // Récupérer toutes les dates de consultations
    @Query("SELECT c.dateConsultation FROM Consultation c")
    List<LocalDate> findAllDates();

    // Compter le nombre de consultations par date
    @Query("SELECT COUNT(c) FROM Consultation c WHERE c.dateConsultation = :date")
    long countByDateConsultation(LocalDate date);
}
