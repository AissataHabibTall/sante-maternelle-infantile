package gn.kofi.gestionMaternelle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import gn.kofi.gestionMaternelle.entities.Notification;

import java.time.LocalDateTime;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByPatientId(Long patientId);
    List<Notification> findByEnfantId(Long enfantId);
    List<Notification> findByLueFalse(); // notifications non lues

    // ✅ Requête corrigée
    @Query("SELECT n.dateEnvoi FROM Notification n WHERE n.dateEnvoi IS NOT NULL")
    List<LocalDateTime> findAllDates();
}
