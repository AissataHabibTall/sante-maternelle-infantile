package gn.kofi.gestionMaternelle.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;

    private String email; // AJOUTÉ

    private LocalDate dateNaissance;
    private String adresse;
    private String telephone;
    private String sexe;

    private String groupeSanguin;

    private String type;

    @Column(length = 2000)
    private String antecedents;

    private Integer nombreGrossesses;
    private Boolean grossesseEnCours;
    
    private String photoUrl;

    // ====== RELATION ONE-TO-ONE AVEC UTILISATEUR ======
    @OneToOne
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur utilisateur;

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

    public String getEmail() {  // AJOUTÉ
        return email;
    }

    public void setEmail(String email) {  // AJOUTÉ
        this.email = email;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public String getGroupeSanguin() {
        return groupeSanguin;
    }

    public void setGroupeSanguin(String groupeSanguin) {
        this.groupeSanguin = groupeSanguin;
    }

    public String getAntecedents() {
        return antecedents;
    }

    public void setAntecedents(String antecedents) {
        this.antecedents = antecedents;
    }

    public Integer getNombreGrossesses() {
        return nombreGrossesses;
    }

    public void setNombreGrossesses(Integer nombreGrossesses) {
        this.nombreGrossesses = nombreGrossesses;
    }

    public Boolean getGrossesseEnCours() {
        return grossesseEnCours;
    }

    public void setGrossesseEnCours(Boolean grossesseEnCours) {
        this.grossesseEnCours = grossesseEnCours;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    
    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }
}
