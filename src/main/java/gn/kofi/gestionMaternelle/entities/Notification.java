package gn.kofi.gestionMaternelle.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // exemple : RENDEZVOUS, VACCINATION, ALERTE_MEDICALE

    @Column(length = 2000)
    private String message;

    private LocalDateTime dateEnvoi;

    private boolean lue; // true si l'utilisateur a consulté la notification

    // Relation optionnelle avec patient
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    // Relation optionnelle avec enfant (pour vaccination)
    @ManyToOne
    @JoinColumn(name = "enfant_id")
    private Enfant enfant;

    // ===== Getters et Setters =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getDateEnvoi() {
        return dateEnvoi;
    }

    public void setDateEnvoi(LocalDateTime dateEnvoi) {
        this.dateEnvoi = dateEnvoi;
    }

    public boolean isLue() {
        return lue;
    }

    public void setLue(boolean lue) {
        this.lue = lue;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Enfant getEnfant() {
        return enfant;
    }

    public void setEnfant(Enfant enfant) {
        this.enfant = enfant;
    }
}
