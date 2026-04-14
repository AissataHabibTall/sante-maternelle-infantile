package gn.kofi.gestionMaternelle.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "enfants")
public class Enfant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private Double poidsNaissance;
    private Double tailleNaissance;
    private String sexe;

    // Relation avec la mère (Patient)
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient mere;

    // Relation avec les vaccinations
    @OneToMany(mappedBy = "enfant", cascade = CascadeType.ALL)
    private List<Vaccination> vaccinations;

    // ===== Getters et Setters =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public Double getPoidsNaissance() {
        return poidsNaissance;
    }

    public void setPoidsNaissance(Double poidsNaissance) {
        this.poidsNaissance = poidsNaissance;
    }

    public Double getTailleNaissance() {
        return tailleNaissance;
    }

    public void setTailleNaissance(Double tailleNaissance) {
        this.tailleNaissance = tailleNaissance;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public Patient getMere() {
        return mere;
    }

    public void setMere(Patient mere) {
        this.mere = mere;
    }

    public List<Vaccination> getVaccinations() {
        return vaccinations;
    }

    public void setVaccinations(List<Vaccination> vaccinations) {
        this.vaccinations = vaccinations;
    }
}
