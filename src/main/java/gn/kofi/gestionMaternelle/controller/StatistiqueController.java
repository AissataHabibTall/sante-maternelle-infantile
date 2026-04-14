package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin/statistiques")
public class StatistiqueController {

    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private ConsultationRepository consultationRepository;
    @Autowired
    private AccouchementRepository accouchementRepository;
    @Autowired
    private EnfantRepository enfantRepository;
    @Autowired
    private VaccinationRepository vaccinationRepository;
    @Autowired
    private RendezVousRepository rendezVousRepository;
    @Autowired
    private UtilisateurRepository utilisateurRepository;
    @Autowired
    private MessageRepository messageRepository;
    @Autowired
    private NotificationRepository notificationRepository;

    @GetMapping
    public String statistiques(Model model) {

        // ✅ Statistiques globales (totaux)
        List<Map<String, Object>> stats = List.of(
                Map.of("nom", "Patients", "valeur", patientRepository.count(), "lien", "/admin/patients"),
                Map.of("nom", "Consultations", "valeur", consultationRepository.count(), "lien", "/admin/consultations"),
                Map.of("nom", "Accouchements", "valeur", accouchementRepository.count(), "lien", "/admin/accouchements"),
                Map.of("nom", "Enfants", "valeur", enfantRepository.count(), "lien", "/admin/enfants"),
                Map.of("nom", "Vaccinations", "valeur", vaccinationRepository.count(), "lien", "/admin/vaccinations"),
                Map.of("nom", "Rendez-vous", "valeur", rendezVousRepository.count(), "lien", "/admin/rendezvous"),
                Map.of("nom", "Utilisateurs", "valeur", utilisateurRepository.count(), "lien", "/admin/utilisateurs"),
                Map.of("nom", "Messages", "valeur", messageRepository.count(), "lien", "/admin/messages"),
                Map.of("nom", "Notifications", "valeur", notificationRepository.count(), "lien", "/admin/notifications")
        );
        model.addAttribute("stats", stats);

        // ✅ Statistiques par mois (gestion dynamique selon les repos)
        model.addAttribute("consultationsParMois", getCountSafely(consultationRepository));
        model.addAttribute("accouchementsParMois", getCountSafely(accouchementRepository));
        model.addAttribute("vaccinationsParMois", getCountSafely(vaccinationRepository));
        model.addAttribute("messagesParMois", getCountSafely(messageRepository));
        model.addAttribute("notificationsParMois", getCountSafely(notificationRepository));

        return "Statistiques/statistiqueIndex";
    }

    /**
     * 🔹 Essaie d’appeler findAllDates() dans le repository.
     * Si la méthode existe et renvoie une liste de dates, on compte les éléments par mois.
     * Si elle n’existe pas, renvoie 12 zéros.
     */
    private List<Long> getCountSafely(Object repository) {
        try {
            var method = repository.getClass().getMethod("findAllDates");
            @SuppressWarnings("unchecked")
            List<?> dates = (List<?>) method.invoke(repository);
            return getCountByMonth(dates);
        } catch (Exception e) {
            // Si la méthode n'existe pas ou échoue, renvoie 0 pour chaque mois
            return Collections.nCopies(12, 0L);
        }
    }

    /**
     * 🔹 Compte le nombre d’éléments par mois à partir d’une liste de LocalDate ou LocalDateTime.
     */
    private List<Long> getCountByMonth(List<?> list) {
        if (list == null || list.isEmpty()) {
            return Collections.nCopies(12, 0L);
        }

        Map<Month, Long> grouped = list.stream()
                .map(date -> {
                    if (date instanceof LocalDateTime ldt) return ldt.getMonth();
                    if (date instanceof LocalDate ld) return ld.getMonth();
                    return null;
                })
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(m -> m, Collectors.counting()));

        List<Long> counts = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {
            counts.add(grouped.getOrDefault(Month.of(i), 0L));
        }

        return counts;
    }
}
