package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.entities.Consultation;
import gn.kofi.gestionMaternelle.entities.Patient;
import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.enums.Role;
import gn.kofi.gestionMaternelle.service.ConsultationService;
import gn.kofi.gestionMaternelle.service.PatientService;
import gn.kofi.gestionMaternelle.service.UtilisateurService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/consultations")
public class ConsultationController {

    private final ConsultationService consultationService;
    private final PatientService patientService;
    private final UtilisateurService utilisateurService;

    public ConsultationController(ConsultationService consultationService,
                                  PatientService patientService,
                                  UtilisateurService utilisateurService) {
        this.consultationService = consultationService;
        this.patientService = patientService;
        this.utilisateurService = utilisateurService;
    }

    // Liste des consultations
    @GetMapping
    public String index(Model model) {
        model.addAttribute("consultations", consultationService.findAll());
        return "Consultations/consultationIndex";
    }

    // Formulaire de création
    @GetMapping("/create")
    public String create(Model model) {
        Consultation consultation = new Consultation();
        List<Patient> patients = patientService.findAll();
        List<Utilisateur> medecins = utilisateurService.findByRole(Role.MEDECIN);

        model.addAttribute("consultation", consultation);
        model.addAttribute("patients", patients);
        model.addAttribute("medecins", medecins);
        return "Consultations/consultationCreate";
    }

    // Enregistrement
    @PostMapping("/save")
    public String save(@ModelAttribute("consultation") Consultation consultation) {
        consultationService.save(consultation);
        return "redirect:/admin/consultations";
    }

    // Détails
    @GetMapping("/details/{id}")
    public String details(@PathVariable Long id, Model model) {
        Consultation consultation = consultationService.findById(id).orElse(null);
        if (consultation == null) {
            return "redirect:/admin/consultations";
        }
        model.addAttribute("consultation", consultation);
        return "Consultations/consultationDetails";
    }

    // Formulaire d'édition
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Consultation consultation = consultationService.findById(id).orElse(null);
        if (consultation == null) {
            return "redirect:/admin/consultations";
        }

        List<Patient> patients = patientService.findAll();
        List<Utilisateur> medecins = utilisateurService.findByRole(Role.MEDECIN);

        model.addAttribute("consultation", consultation);
        model.addAttribute("patients", patients);
        model.addAttribute("medecins", medecins);
        return "Consultations/consultationEdit";
    }

    // Mise à jour
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("consultation") Consultation consultation) {
        // s'assurer que l'id est appliqué
        consultation.setId(id);
        consultationService.save(consultation);
        return "redirect:/admin/consultations";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        consultationService.delete(id);
        return "redirect:/admin/consultations";
    }
}
