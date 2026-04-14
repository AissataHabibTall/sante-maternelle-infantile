package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.entities.Accouchement;
import gn.kofi.gestionMaternelle.entities.Patient;
import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.enums.Role;
import gn.kofi.gestionMaternelle.service.AccouchementService;
import gn.kofi.gestionMaternelle.service.PatientService;
import gn.kofi.gestionMaternelle.service.UtilisateurService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/accouchements")
public class AccouchementController {

    private final AccouchementService accouchementService;
    private final PatientService patientService;
    private final UtilisateurService utilisateurService;

    public AccouchementController(AccouchementService accouchementService,
                                 PatientService patientService,
                                 UtilisateurService utilisateurService) {
        this.accouchementService = accouchementService;
        this.patientService = patientService;
        this.utilisateurService = utilisateurService;
    }

    // Liste des accouchements
    @GetMapping
    public String index(Model model) {
        List<Accouchement> accouchements = accouchementService.findAll();
        model.addAttribute("accouchements", accouchements);
        return "Accouchements/accouchementIndex";
    }

    // Formulaire de création
    @GetMapping("/create")
    public String create(Model model) {
        Accouchement accouchement = new Accouchement();
        List<Patient> patients = patientService.findAll();
        List<Utilisateur> medecins = utilisateurService.findByRole(Role.MEDECIN);

        model.addAttribute("accouchement", accouchement);
        model.addAttribute("patients", patients);
        model.addAttribute("medecins", medecins);
        return "Accouchements/accouchementCreate";
    }

    // Enregistrement
    @PostMapping("/save")
    public String save(@ModelAttribute("accouchement") Accouchement accouchement) {
        accouchementService.save(accouchement);
        return "redirect:/admin/accouchements";
    }

    // Détails d’un accouchement
    @GetMapping("/details/{id}")
    public String details(@PathVariable Long id, Model model) {
        Accouchement accouchement = accouchementService.findById(id).orElse(null);
        if (accouchement == null) {
            return "redirect:/admin/accouchements";
        }
        model.addAttribute("accouchement", accouchement);
        return "Accouchements/accouchementDetails";
    }

    // Formulaire d’édition
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Accouchement accouchement = accouchementService.findById(id).orElse(null);
        if (accouchement == null) {
            return "redirect:/admin/accouchements";
        }
        List<Patient> patients = patientService.findAll();
        List<Utilisateur> medecins = utilisateurService.findByRole(Role.MEDECIN);

        model.addAttribute("accouchement", accouchement);
        model.addAttribute("patients", patients);
        model.addAttribute("medecins", medecins);
        return "Accouchements/accouchementEdit";
    }

    // Mise à jour
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("accouchement") Accouchement accouchement) {
        accouchement.setId(id);
        accouchementService.save(accouchement);
        return "redirect:/admin/accouchements";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        accouchementService.delete(id);
        return "redirect:/admin/accouchements";
    }
}
