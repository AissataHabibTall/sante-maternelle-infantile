package gn.kofi.gestionMaternelle.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import gn.kofi.gestionMaternelle.repository.*;

import java.time.LocalDate;

@Controller
public class DashboardController {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private EnfantRepository enfantRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private ConsultationRepository consultationRepository;

    @Autowired
    private AccouchementRepository accouchementRepository;

    @Autowired
    private RendezVousRepository rendezVousRepository;

    @Autowired
    private VaccinationRepository vaccinationRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private MessageRepository messageRepository;

    @GetMapping("/admin/dashboard")
    public String showDashboard(Model model) {

        // 🔹 Comptages globaux
        //long totalPatients = patientRepository.count();
        //long totalEnfants = enfantRepository.count();
        //long totalUtilisateurs = utilisateurRepository.count();
        //long totalAccouchements = accouchementRepository.count();
        //long totalRendezVous = rendezVousRepository.count();
        //long totalVaccinations = vaccinationRepository.count();
        //long totalNotifications = notificationRepository.count();
        //long totalMessages = messageRepository.count();

        // 🔹 Consultations du jour
        //long consultationsDuJour = consultationRepository.countByDateConsultation(LocalDate.now());

        // 🔹 Envoi des données au modèle Thymeleaf
        //model.addAttribute("totalPatients", totalPatients);
        //model.addAttribute("totalEnfants", totalEnfants);
        //model.addAttribute("totalUtilisateurs", totalUtilisateurs);
        //model.addAttribute("consultationsDuJour", consultationsDuJour);
        //model.addAttribute("totalAccouchements", totalAccouchements);
        //model.addAttribute("totalRendezVous", totalRendezVous);
        //model.addAttribute("totalVaccinations", totalVaccinations);
        //model.addAttribute("totalNotifications", totalNotifications);
        //model.addAttribute("totalMessages", totalMessages);

        // 🔹 Retour vers le template dashboard.html
        return "dashboard";
    }
}
