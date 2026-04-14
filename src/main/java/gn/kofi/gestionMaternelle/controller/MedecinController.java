package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.entities.Consultation;
import gn.kofi.gestionMaternelle.entities.RendezVous;
import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.enums.Role;
import gn.kofi.gestionMaternelle.repository.ConsultationRepository;
import gn.kofi.gestionMaternelle.repository.RendezVousRepository;
import gn.kofi.gestionMaternelle.repository.UtilisateurRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/medecin")
public class MedecinController {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private RendezVousRepository rendezVousRepository;

    @Autowired
    private ConsultationRepository consultationRepository;

    // ===================== DASHBOARD =====================
    @GetMapping("/dashboard")
    public String dashboard() {
        return "Medecins/dashboard";
    }

    // ===================== RENDEZ-VOUS =====================
    @GetMapping("/rendez-vous")
    public String voirRendezVous(Model model, Principal principal) {
        Utilisateur medecin = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        if (medecin == null) return "redirect:/login";

        List<RendezVous> rdvList = rendezVousRepository.findByMedecinId(medecin.getId());
        model.addAttribute("medecin", medecin);
        model.addAttribute("rendezVousList", rdvList);

        return "Medecins/rendez-vous";
    }

    @GetMapping("/rendez-vous/{id}")
    public String detailsRendezVous(@PathVariable Long id, Model model, Principal principal) {
        Utilisateur medecin = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        RendezVous rdv = rendezVousRepository.findById(id).orElse(null);

        if (rdv == null || rdv.getMedecin() == null || !rdv.getMedecin().getId().equals(medecin.getId())) {
            return "redirect:/medecin/rendez-vous";
        }

        model.addAttribute("rdv", rdv);
        return "Medecins/rendez-vous-details";
    }

    @PostMapping("/rendez-vous/{id}/validate")
    public String validerRendezVous(@PathVariable Long id, Principal principal) {
        Utilisateur medecin = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        RendezVous rdv = rendezVousRepository.findById(id).orElse(null);

        if (rdv != null && rdv.getMedecin() != null &&
            rdv.getMedecin().getId().equals(medecin.getId()) &&
            "EN_ATTENTE".equals(rdv.getStatut())) {

            rdv.setStatut("VALIDE");
            rendezVousRepository.save(rdv);
        }

        return "redirect:/medecin/rendez-vous";
    }

    @PostMapping("/rendez-vous/{id}/cancel")
    public String annulerRendezVous(@PathVariable Long id, Principal principal) {
        Utilisateur medecin = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        RendezVous rdv = rendezVousRepository.findById(id).orElse(null);

        if (rdv != null && rdv.getMedecin() != null &&
            rdv.getMedecin().getId().equals(medecin.getId()) &&
            "EN_ATTENTE".equals(rdv.getStatut())) {

            rdv.setStatut("ANNULE");
            rendezVousRepository.save(rdv);
        }

        return "redirect:/medecin/rendez-vous";
    }

    @PostMapping("/rendez-vous/{id}/delete")
    public String supprimerRendezVous(@PathVariable Long id, Principal principal) {
        Utilisateur medecin = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        RendezVous rdv = rendezVousRepository.findById(id).orElse(null);

        if (rdv != null && rdv.getMedecin() != null &&
            rdv.getMedecin().getId().equals(medecin.getId())) {

            rdv.setStatut("SUPPRIME");
            rendezVousRepository.save(rdv);
        }

        return "redirect:/medecin/rendez-vous";
    }

    // ===================== CONSULTATIONS =====================
    @GetMapping("/consultations")
    public String listerConsultations(Model model, Principal principal) {
        Utilisateur medecin = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        if (medecin == null) return "redirect:/login";

        List<Consultation> consultations = consultationRepository.findByMedecinId(medecin.getId());
        model.addAttribute("consultations", consultations);
        return "Medecins/consultations";
    }

    @GetMapping("/consultations/ajouter/{rdvId}")
    public String formAjouterConsultation(@PathVariable Long rdvId, Model model) {
        RendezVous rdv = rendezVousRepository.findById(rdvId).orElse(null);
        if (rdv == null || !"VALIDE".equals(rdv.getStatut())) {
            return "redirect:/medecin/rendez-vous";
        }

        model.addAttribute("rdvId", rdvId);
        model.addAttribute("rdv", rdv);
        model.addAttribute("consultation", new Consultation());
        return "Medecins/consultation-ajouter";
    }

    @PostMapping("/consultations/ajouter")
    public String ajouterConsultation(@ModelAttribute Consultation consultation,
                                      @RequestParam Long rdvId,
                                      Principal principal) {
        Utilisateur medecin = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        RendezVous rdv = rendezVousRepository.findById(rdvId).orElse(null);

        if (medecin != null && rdv != null && "VALIDE".equals(rdv.getStatut())) {
            consultation.setMedecin(medecin);
            consultation.setPatient(rdv.getPatient()); // maintenant compatible
            consultation.setDateConsultation(LocalDate.now());
            consultationRepository.save(consultation);
        }

        return "redirect:/medecin/consultations";
    }

    @GetMapping("/consultations/{id}")
    public String detailsConsultation(@PathVariable Long id, Model model, Principal principal) {
        Consultation consultation = consultationRepository.findById(id).orElse(null);
        Utilisateur medecin = utilisateurRepository.findByEmail(principal.getName()).orElse(null);

        if (consultation == null || !consultation.getMedecin().getId().equals(medecin.getId())) {
            return "redirect:/medecin/consultations";
        }

        model.addAttribute("consultation", consultation);
        return "Medecins/consultation-details";
    }

    @PostMapping("/consultations/{id}/delete")
    public String supprimerConsultation(@PathVariable Long id, Principal principal) {
        Consultation consultation = consultationRepository.findById(id).orElse(null);
        Utilisateur medecin = utilisateurRepository.findByEmail(principal.getName()).orElse(null);

        if (consultation != null && consultation.getMedecin().getId().equals(medecin.getId())) {
            consultationRepository.delete(consultation);
        }

        return "redirect:/medecin/consultations";
    }

    // ===================== DOSSIER PATIENTS =====================
    @GetMapping("/patients")
    public String dossierPatients(Model model) {
        List<Utilisateur> patients = utilisateurRepository.findByRole(Role.PATIENT);
        model.addAttribute("patients", patients);
        return "Medecins/patients";
    }

    @GetMapping("/patients/{id}")
    public String detailsPatient(@PathVariable Long id, Model model, Principal principal) {
        Utilisateur medecin = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        Utilisateur patient = utilisateurRepository.findById(id).orElse(null);

        if (patient == null || patient.getRole() != Role.PATIENT) {
            return "redirect:/medecin/patients";
        }

        List<Consultation> consultations =
                consultationRepository.findByPatientIdAndMedecinId(patient.getId(), medecin.getId());

        model.addAttribute("patient", patient);
        model.addAttribute("consultations", consultations);

        return "Medecins/patient-details";
    }
}
