package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.entities.Patient;
import gn.kofi.gestionMaternelle.entities.RendezVous;
import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.enums.Role;
import gn.kofi.gestionMaternelle.service.PatientService;
import gn.kofi.gestionMaternelle.service.RendezVousService;
import gn.kofi.gestionMaternelle.service.UtilisateurService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/rendezvous")
public class RendezVousController {

    private final RendezVousService rendezVousService;
    private final PatientService patientService;
    private final UtilisateurService utilisateurService;

    public RendezVousController(RendezVousService rendezVousService,
                                PatientService patientService,
                                UtilisateurService utilisateurService) {
        this.rendezVousService = rendezVousService;
        this.patientService = patientService;
        this.utilisateurService = utilisateurService;
    }

    // Liste des rendez-vous
    @GetMapping
    public String index(Model model) {
        List<RendezVous> rendezVousList = rendezVousService.findAll();
        model.addAttribute("rendezVousList", rendezVousList);
        return "RendezVous/rendezVousIndex";
    }

    // Formulaire de création
    @GetMapping("/create")
    public String create(Model model) {
        RendezVous rendezVous = new RendezVous();
        List<Patient> patients = patientService.findAll();
        List<Utilisateur> medecins = utilisateurService.findByRole(Role.MEDECIN);

        model.addAttribute("rendezVous", rendezVous);
        model.addAttribute("patients", patients);
        model.addAttribute("medecins", medecins);
        return "RendezVous/rendezVousCreate";
    }

    // Enregistrement
    @PostMapping("/save")
    public String save(@ModelAttribute("rendezVous") RendezVous rendezVous) {
        rendezVousService.save(rendezVous);
        return "redirect:/admin/rendezvous";
    }

    // Détails d’un rendez-vous
    @GetMapping("/details/{id}")
    public String details(@PathVariable Long id, Model model) {
        RendezVous rendezVous = rendezVousService.findById(id).orElse(null);
        if (rendezVous == null) {
            return "redirect:/admin/rendezvous";
        }
        model.addAttribute("rendezVous", rendezVous);
        return "RendezVous/rendezVousDetails";
    }

    // Formulaire d’édition
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        RendezVous rendezVous = rendezVousService.findById(id).orElse(null);
        if (rendezVous == null) {
            return "redirect:/admin/rendezvous";
        }
        List<Patient> patients = patientService.findAll();
        List<Utilisateur> medecins = utilisateurService.findByRole(Role.MEDECIN);

        model.addAttribute("rendezVous", rendezVous);
        model.addAttribute("patients", patients);
        model.addAttribute("medecins", medecins);
        return "RendezVous/rendezVousEdit";
    }

    // Mise à jour
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("rendezVous") RendezVous rendezVous) {
        rendezVous.setId(id);
        rendezVousService.save(rendezVous);
        return "redirect:/admin/rendezvous";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        rendezVousService.delete(id);
        return "redirect:/admin/rendezvous";
    }
}
