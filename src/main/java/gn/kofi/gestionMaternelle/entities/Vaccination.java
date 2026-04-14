package gn.kofi.gestionMaternelle.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "vaccinations")
public class Vaccination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String typeVaccin;

    private LocalDate datePrevue;
    private LocalDate dateEffectuee;

    private String statut; // exemple : PREVUE, FAITE, EN_RETARD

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

    public String getTypeVaccin() {
        return typeVaccin;
    }

    public void setTypeVaccin(String typeVaccin) {
        this.typeVaccin = typeVaccin;
    }

    public LocalDate getDatePrevue() {
        return datePrevue;
    }

    public void setDatePrevue(LocalDate datePrevue) {
        this.datePrevue = datePrevue;
    }

    public LocalDate getDateEffectuee() {
        return dateEffectuee;
    }

    public void setDateEffectuee(LocalDate dateEffectuee) {
        this.dateEffectuee = dateEffectuee;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Enfant getEnfant() {
        return enfant;
    }

    public void setEnfant(Enfant enfant) {
        this.enfant = enfant;
    }
}
