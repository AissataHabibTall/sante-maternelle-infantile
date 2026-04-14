package gn.kofi.gestionMaternelle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import gn.kofi.gestionMaternelle.entities.Enfant;
import java.util.List;

public interface EnfantRepository extends JpaRepository<Enfant, Long> {
    List<Enfant> findByMereId(Long patientId);
}
