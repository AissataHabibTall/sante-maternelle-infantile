package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.entities.Enfant;
import gn.kofi.gestionMaternelle.entities.Patient;
import gn.kofi.gestionMaternelle.service.EnfantService;
import gn.kofi.gestionMaternelle.service.PatientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/enfants")
public class EnfantController {

    private final EnfantService enfantService;
    private final PatientService patientService;

    public EnfantController(EnfantService enfantService,
                           PatientService patientService) {
        this.enfantService = enfantService;
        this.patientService = patientService;
    }

    // Liste des enfants
    @GetMapping
    public String index(Model model) {
        List<Enfant> enfants = enfantService.findAll();
        model.addAttribute("enfants", enfants);
        return "Enfants/enfantIndex";
    }

    // Formulaire de création
    @GetMapping("/create")
    public String create(Model model) {
        Enfant enfant = new Enfant();
        List<Patient> patients = patientService.findAll();

        model.addAttribute("enfant", enfant);
        model.addAttribute("patients", patients);
        return "Enfants/enfantCreate";
    }

    // Enregistrement
    @PostMapping("/save")
    public String save(@ModelAttribute("enfant") Enfant enfant) {
        enfantService.save(enfant);
        return "redirect:/admin/enfants";
    }

    // Détails d’un enfant
    @GetMapping("/details/{id}")
    public String details(@PathVariable Long id, Model model) {
        Enfant enfant = enfantService.findById(id).orElse(null);
        if (enfant == null) {
            return "redirect:/admin/enfants";
        }
        model.addAttribute("enfant", enfant);
        return "Enfants/enfantDetails";
    }

    // Formulaire d’édition
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Enfant enfant = enfantService.findById(id).orElse(null);
        if (enfant == null) {
            return "redirect:/admin/enfants";
        }
        List<Patient> patients = patientService.findAll();

        model.addAttribute("enfant", enfant);
        model.addAttribute("patients", patients);
        return "Enfants/enfantEdit";
    }

    // Mise à jour
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("enfant") Enfant enfant) {
        enfant.setId(id);
        enfantService.save(enfant);
        return "redirect:/admin/enfants";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        enfantService.delete(id);
        return "redirect:/admin/enfants";
    }
}
