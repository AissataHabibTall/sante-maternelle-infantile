package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.entities.Notification;
import gn.kofi.gestionMaternelle.entities.Patient;
import gn.kofi.gestionMaternelle.entities.Enfant;
import gn.kofi.gestionMaternelle.service.NotificationService;
import gn.kofi.gestionMaternelle.service.PatientService;
import gn.kofi.gestionMaternelle.service.EnfantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin/notifications")
public class NotificationController {

    private final NotificationService notificationService;
    private final PatientService patientService;
    private final EnfantService enfantService;

    public NotificationController(NotificationService notificationService,
                                  PatientService patientService,
                                  EnfantService enfantService) {
        this.notificationService = notificationService;
        this.patientService = patientService;
        this.enfantService = enfantService;
    }

    // Liste des notifications
    @GetMapping
    public String index(Model model) {
        List<Notification> notifications = notificationService.findAll();
        model.addAttribute("notifications", notifications);
        return "Notifications/notificationIndex";
    }

    // Formulaire de création
    @GetMapping("/create")
    public String create(Model model) {
        Notification notification = new Notification();
        List<Patient> patients = patientService.findAll();
        List<Enfant> enfants = enfantService.findAll();

        model.addAttribute("notification", notification);
        model.addAttribute("patients", patients);
        model.addAttribute("enfants", enfants);
        return "Notifications/notificationCreate";
    }

    // Enregistrement
    @PostMapping("/save")
    public String save(@ModelAttribute("notification") Notification notification) {
        notificationService.save(notification);
        return "redirect:/admin/notifications";
    }

    // Détails d’une notification
    @GetMapping("/details/{id}")
    public String details(@PathVariable Long id, Model model) {
        Optional<Notification> opt = notificationService.findById(id);
        if (opt.isEmpty()) {
            return "redirect:/admin/notifications";
        }
        Notification notification = opt.get();
        model.addAttribute("notification", notification);
        return "Notifications/notificationDetails";
    }

    // Formulaire d’édition
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Optional<Notification> opt = notificationService.findById(id);
        if (opt.isEmpty()) {
            return "redirect:/admin/notifications";
        }
        Notification notification = opt.get();
        List<Patient> patients = patientService.findAll();
        List<Enfant> enfants = enfantService.findAll();

        model.addAttribute("notification", notification);
        model.addAttribute("patients", patients);
        model.addAttribute("enfants", enfants);
        return "Notifications/notificationEdit";
    }

    // Mise à jour
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("notification") Notification notification) {
        notification.setId(id);
        notificationService.save(notification);
        return "redirect:/admin/notifications";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        notificationService.delete(id);
        return "redirect:/admin/notifications";
    }
}
