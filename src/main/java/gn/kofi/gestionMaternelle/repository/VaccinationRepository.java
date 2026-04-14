package gn.kofi.gestionMaternelle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import gn.kofi.gestionMaternelle.entities.Vaccination;

import java.time.LocalDate;
import java.util.List;

public interface VaccinationRepository extends JpaRepository<Vaccination, Long> {
    List<Vaccination> findByEnfantId(Long enfantId);
    
    @Query("SELECT v.datePrevue FROM Vaccination v WHERE v.datePrevue IS NOT NULL")
    List<LocalDate> findAllDatesPrevues();
    
    @Query("SELECT v.dateEffectuee FROM Vaccination v WHERE v.dateEffectuee IS NOT NULL")
    List<LocalDate> findAllDatesEffectuees();
}
