package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.entities.Vaccination;
import gn.kofi.gestionMaternelle.entities.Enfant;
import gn.kofi.gestionMaternelle.service.VaccinationService;
import gn.kofi.gestionMaternelle.service.EnfantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/vaccinations")
public class VaccinationController {

    private final VaccinationService vaccinationService;
    private final EnfantService enfantService;

    public VaccinationController(VaccinationService vaccinationService, EnfantService enfantService) {
        this.vaccinationService = vaccinationService;
        this.enfantService = enfantService;
    }

    // Liste des vaccinations
    @GetMapping
    public String index(Model model) {
        List<Vaccination> vaccinations = vaccinationService.findAll();
        model.addAttribute("vaccinations", vaccinations);
        return "Vaccinations/vaccinationIndex";
    }

    // Formulaire de création
    @GetMapping("/create")
    public String create(Model model) {
        Vaccination vaccination = new Vaccination();
        List<Enfant> enfants = enfantService.findAll();

        model.addAttribute("vaccination", vaccination);
        model.addAttribute("enfants", enfants);
        return "Vaccinations/vaccinationCreate";
    }

    // Enregistrement
    @PostMapping("/save")
    public String save(@ModelAttribute("vaccination") Vaccination vaccination) {
        vaccinationService.save(vaccination);
        return "redirect:/admin/vaccinations";
    }

    // Détails d’une vaccination
    @GetMapping("/details/{id}")
    public String details(@PathVariable Long id, Model model) {
        Vaccination vaccination = vaccinationService.findById(id).orElse(null);
        if (vaccination == null) {
            return "redirect:/admin/vaccinations";
        }
        model.addAttribute("vaccination", vaccination);
        return "Vaccinations/vaccinationDetails";
    }

    // Formulaire d’édition
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Vaccination vaccination = vaccinationService.findById(id).orElse(null);
        if (vaccination == null) {
            return "redirect:/admin/vaccinations";
        }
        List<Enfant> enfants = enfantService.findAll();

        model.addAttribute("vaccination", vaccination);
        model.addAttribute("enfants", enfants);
        return "Vaccinations/vaccinationEdit";
    }

    // Mise à jour
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("vaccination") Vaccination vaccination) {
        vaccination.setId(id);
        vaccinationService.save(vaccination);
        return "redirect:/admin/vaccinations";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        vaccinationService.delete(id);
        return "redirect:/admin/vaccinations";
    }
}
