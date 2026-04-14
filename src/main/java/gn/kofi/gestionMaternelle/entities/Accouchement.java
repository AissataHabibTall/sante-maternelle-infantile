package gn.kofi.gestionMaternelle.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "accouchements")
public class Accouchement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateAccouchement;

    private String typeAccouchement; // exemple : normal, césarienne
    private String lieuAccouchement;
    private String complications;

    @ManyToOne
    @JoinColumn(name = "medecin_id")
    private Utilisateur medecin;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    // ===== Getters et Setters =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDateAccouchement() {
        return dateAccouchement;
    }

    public void setDateAccouchement(LocalDate dateAccouchement) {
        this.dateAccouchement = dateAccouchement;
    }

    public String getTypeAccouchement() {
        return typeAccouchement;
    }

    public void setTypeAccouchement(String typeAccouchement) {
        this.typeAccouchement = typeAccouchement;
    }

    public String getLieuAccouchement() {
        return lieuAccouchement;
    }

    public void setLieuAccouchement(String lieuAccouchement) {
        this.lieuAccouchement = lieuAccouchement;
    }

    public String getComplications() {
        return complications;
    }

    public void setComplications(String complications) {
        this.complications = complications;
    }

    public Utilisateur getMedecin() {
        return medecin;
    }

    public void setMedecin(Utilisateur medecin) {
        this.medecin = medecin;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
}
