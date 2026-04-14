package gn.kofi.gestionMaternelle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import gn.kofi.gestionMaternelle.entities.RendezVous;
import java.util.List;

public interface RendezVousRepository extends JpaRepository<RendezVous, Long> {
    List<RendezVous> findByPatientId(Long patientId);
    List<RendezVous> findByMedecinId(Long medecinId);
}
