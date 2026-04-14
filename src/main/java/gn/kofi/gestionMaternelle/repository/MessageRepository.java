package gn.kofi.gestionMaternelle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import gn.kofi.gestionMaternelle.entities.Message;

import java.time.LocalDate;
//import java.time.LocalDateTime;
import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByExpediteurId(Long expediteurId);
    List<Message> findByDestinataireId(Long destinataireId);
    List<Message> findByDestinataireIdAndLuFalse(Long destinataireId); // messages non lus
    
    @Query("SELECT m.dateEnvoi FROM Message m")
    List<LocalDate> findAllDates();


}
