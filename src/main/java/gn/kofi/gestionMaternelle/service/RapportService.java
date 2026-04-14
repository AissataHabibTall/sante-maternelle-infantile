package gn.kofi.gestionMaternelle.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import gn.kofi.gestionMaternelle.entities.Consultation;
import gn.kofi.gestionMaternelle.entities.Accouchement;
import gn.kofi.gestionMaternelle.entities.Vaccination;
import gn.kofi.gestionMaternelle.entities.Rapport;
import gn.kofi.gestionMaternelle.repository.ConsultationRepository;
import gn.kofi.gestionMaternelle.repository.AccouchementRepository;
import gn.kofi.gestionMaternelle.repository.VaccinationRepository;
import gn.kofi.gestionMaternelle.repository.RapportRepository;

@Service
public class RapportService {

    private final ConsultationRepository consultationRepo;
    private final AccouchementRepository accouchementRepo;
    private final VaccinationRepository vaccinationRepo;
    private final RapportRepository rapportRepo;

    public RapportService(ConsultationRepository consultationRepo,
                          AccouchementRepository accouchementRepo,
                          VaccinationRepository vaccinationRepo,
                          RapportRepository rapportRepo) {
        this.consultationRepo = consultationRepo;
        this.accouchementRepo = accouchementRepo;
        this.vaccinationRepo = vaccinationRepo;
        this.rapportRepo = rapportRepo;
    }

    // Calcul et sauvegarde du nombre de consultations par période
    public Rapport genererRapportConsultations(LocalDate debut, LocalDate fin) {
        long nbConsult = consultationRepo.findAll().stream()
                .filter(c -> !c.getDateConsultation().isBefore(debut) && !c.getDateConsultation().isAfter(fin))
                .count();

        Rapport rapport = new Rapport();
        rapport.setType("CONSULTATIONS");
        rapport.setDescription("Nombre de consultations du " + debut + " au " + fin + " : " + nbConsult);
        rapport.setDateCreation(LocalDateTime.now());

        return rapportRepo.save(rapport);
    }

    // Calcul et sauvegarde du nombre d'accouchements par type
    public Rapport genererRapportAccouchements() {
        Map<String, Long> accouchementsParType = accouchementRepo.findAll().stream()
                .collect(Collectors.groupingBy(Accouchement::getTypeAccouchement, Collectors.counting()));

        Rapport rapport = new Rapport();
        rapport.setType("ACCOUCHEMENTS");
        rapport.setDescription("Nombre d'accouchements par type : " + accouchementsParType);
        rapport.setDateCreation(LocalDateTime.now());

        return rapportRepo.save(rapport);
    }

    // Calcul et sauvegarde du taux de vaccination
    public Rapport genererRapportVaccinations() {
        List<Vaccination> vaccinations = vaccinationRepo.findAll();
        double taux = 0.0;
        if (!vaccinations.isEmpty()) {
            long effectuees = vaccinations.stream().filter(v -> v.getDateEffectuee() != null).count();
            taux = (effectuees * 100.0) / vaccinations.size();
        }

        Rapport rapport = new Rapport();
        rapport.setType("VACCINATIONS");
        rapport.setDescription("Taux de vaccination des enfants : " + String.format("%.2f", taux) + "%");
        rapport.setDateCreation(LocalDateTime.now());

        return rapportRepo.save(rapport);
    }

    // Liste des rapports existants
    public List<Rapport> findAll() {
        return rapportRepo.findAll();
    }

    public Rapport findById(Long id) {
        return rapportRepo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        rapportRepo.deleteById(id);
    }
}
