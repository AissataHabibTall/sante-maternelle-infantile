package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.entities.Patient;
import gn.kofi.gestionMaternelle.entities.RendezVous;
import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.repository.RendezVousRepository;
import gn.kofi.gestionMaternelle.repository.UtilisateurRepository;
import gn.kofi.gestionMaternelle.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Principal;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin/patients")
public class PatientController {

    private final PatientService service;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private RendezVousRepository rendezVousRepository;

    public PatientController(PatientService service) {
        this.service = service;
    }

    // 🔹 Liste des patients
    @GetMapping
    public String index(Model model) {
        model.addAttribute("patients", service.findAll());
        return "Patients/patientindex";
    }

    // 🔹 Formulaire création patient
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "Patients/patientcreate";
    }

    // 🔹 Sauvegarde nouveau patient
    @PostMapping("/create")
    public String save(@ModelAttribute Patient patient) {
        service.save(patient);
        return "redirect:/admin/patients";
    }

    // 🔹 Détails d’un patient
    @GetMapping("/details/{id}")
    public String details(@PathVariable Long id, Model model) {
        Patient patient = service.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient introuvable"));
        model.addAttribute("patient", patient);
        return "Patients/patientdetails";
    }

    // 🔹 Formulaire édition patient
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Patient patient = service.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient introuvable"));
        model.addAttribute("patient", patient);
        return "Patients/patientedit";
    }

    // 🔹 Mise à jour patient
    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Patient patient) {
        patient.setId(id);
        service.save(patient);
        return "redirect:/admin/patients";
    }

    // 🔹 Suppression patient
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/patients";
    }

    
}
