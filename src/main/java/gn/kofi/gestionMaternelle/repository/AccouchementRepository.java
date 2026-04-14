package gn.kofi.gestionMaternelle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import gn.kofi.gestionMaternelle.entities.Accouchement;

import java.time.LocalDate;
import java.util.List;

public interface AccouchementRepository extends JpaRepository<Accouchement, Long> {
    List<Accouchement> findByPatientId(Long patientId);
    
    @Query("SELECT a.dateAccouchement FROM Accouchement a")
    List<LocalDate> findAllDates();

}
