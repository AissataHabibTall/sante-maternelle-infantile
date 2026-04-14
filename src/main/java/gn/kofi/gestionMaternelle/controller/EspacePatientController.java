package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.entities.Patient;
import gn.kofi.gestionMaternelle.entities.RendezVous;
import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.repository.PatientRepository;
import gn.kofi.gestionMaternelle.repository.RendezVousRepository;
import gn.kofi.gestionMaternelle.repository.UtilisateurRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.time.LocalDate;
import java.util.Optional;

@Controller
@RequestMapping("/mon-espace")
public class EspacePatientController {

    private final String UPLOAD_DIR =
            "C:/Users/TALL/Documents/workspace-spring-tool-suite-4-4.26.0.RELEASE/GestionMaternelle/uploads/profils/";

    @Autowired
    private RendezVousRepository rendezVousRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PatientRepository patientRepository;

    private boolean profilMedicalComplet(Patient p) {
        return p.getTelephone() != null &&
                p.getAdresse() != null &&
                p.getSexe() != null &&
                p.getGroupeSanguin() != null &&
                p.getDateNaissance() != null;
    }

    @GetMapping
    public String monEspace(@AuthenticationPrincipal UserDetails details, Model model) {

        if (details == null) return "redirect:/login";

        Utilisateur utilisateur = utilisateurRepository.findByEmail(details.getUsername())
                .orElse(null);

        if (utilisateur == null) return "redirect:/login";

        Patient patient = patientRepository.findByUtilisateur(utilisateur);

        model.addAttribute("utilisateur", utilisateur);
        model.addAttribute("patient", patient);
        model.addAttribute("rendezVousList",
                rendezVousRepository.findByPatientId(patient.getId())
        );

        model.addAttribute("profilComplet", profilMedicalComplet(patient));

        return "Patients/mon-espace";
    }

    @GetMapping("/profil")
    public String afficherProfil(Model model, Principal principal) {

        Utilisateur utilisateur = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        Patient patient = patientRepository.findByUtilisateur(utilisateur);

        model.addAttribute("utilisateur", utilisateur);
        model.addAttribute("patient", patient);

        return "Patients/voir-profil";
    }

    @GetMapping("/profil/edit")
    public String editProfil(Model model, Principal principal) {

        Utilisateur utilisateur = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        Patient patient = patientRepository.findByUtilisateur(utilisateur);

        model.addAttribute("utilisateur", utilisateur);
        model.addAttribute("patient", patient);

        return "Patients/edit-profil";
    }

    @PostMapping("/profil/photo")
    public String uploadPhoto(@RequestParam("id") Long id,
                              @RequestParam("photo") MultipartFile file) throws IOException {

        Utilisateur u = utilisateurRepository.findById(id).orElse(null);
        if (u == null) return "redirect:/mon-espace/profil";

        if (!file.isEmpty()) {

            Files.createDirectories(Paths.get(UPLOAD_DIR));

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path path = Paths.get(UPLOAD_DIR + fileName);

            Files.copy(file.getInputStream(), path);

            u.setPhotoUrl(fileName);
            utilisateurRepository.save(u);

            Patient patient = patientRepository.findByUtilisateur(u);
            if (patient != null) {
                patient.setPhotoUrl(fileName);
                patientRepository.save(patient);
            }
        }

        return "redirect:/mon-espace/profil";
    }

    @PostMapping("/profil/update")
    public String updateProfil(
            @ModelAttribute Utilisateur utilisateurForm,
            @RequestParam(value = "photo", required = false) MultipartFile photo,
            Principal principal,
            RedirectAttributes redirect) {

        Utilisateur utilisateur = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        Patient patient = patientRepository.findByUtilisateur(utilisateur);

        utilisateur.setNom(utilisateurForm.getNom());
        utilisateur.setPrenom(utilisateurForm.getPrenom());
        utilisateur.setEmail(utilisateurForm.getEmail());
        utilisateur.setTelephone(utilisateurForm.getTelephone());
        utilisateur.setAdresse(utilisateurForm.getAdresse());

        patient.setTelephone(utilisateurForm.getTelephone());
        patient.setAdresse(utilisateurForm.getAdresse());

        if (photo != null && !photo.isEmpty()) {

            try {
                Files.createDirectories(Paths.get(UPLOAD_DIR));

                String fileName =
                        System.currentTimeMillis() + "_" + photo.getOriginalFilename();

                photo.transferTo(new File(UPLOAD_DIR + fileName));

                utilisateur.setPhotoUrl(fileName);
                patient.setPhotoUrl(fileName);

            } catch (IOException e) {
                redirect.addFlashAttribute("error", "Erreur upload image");
                return "redirect:/mon-espace/profil";
            }
        }

        utilisateurRepository.save(utilisateur);
        patientRepository.save(patient);

        redirect.addFlashAttribute("success", "Profil mis à jour !");
        return "redirect:/mon-espace/profil";
    }

    @GetMapping("/profil-medical")
    public String afficherProfilMedical(Model model, Principal principal) {

        Utilisateur utilisateur = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        Patient patient = patientRepository.findByUtilisateur(utilisateur);

        model.addAttribute("patient", patient);
        return "Patients/profil-medical";
    }

    @PostMapping("/profil-medical/save")
    public String saveProfilMedical(
            @RequestParam String sexe,
            @RequestParam String telephone,
            @RequestParam String adresse,
            @RequestParam String groupeSanguin,
            @RequestParam LocalDate dateNaissance,
            @RequestParam(required = false) String antecedents,
            @RequestParam(required = false) Integer nombreGrossesses,
            @RequestParam(required = false) Boolean grossesseEnCours,
            Principal principal,
            RedirectAttributes redirect) {

        Utilisateur utilisateur = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        Patient patient = patientRepository.findByUtilisateur(utilisateur);

        patient.setSexe(sexe);
        patient.setTelephone(telephone);
        patient.setAdresse(adresse);
        patient.setGroupeSanguin(groupeSanguin);
        patient.setDateNaissance(dateNaissance);
        patient.setAntecedents(antecedents);
        patient.setNombreGrossesses(nombreGrossesses);
        patient.setGrossesseEnCours(grossesseEnCours);

        utilisateur.setTelephone(telephone);
        utilisateur.setAdresse(adresse);

        patientRepository.save(patient);
        utilisateurRepository.save(utilisateur);

        redirect.addFlashAttribute("success", "Profil médical enregistré !");
        return "redirect:/mon-espace/rendezvous/create";
    }

    @GetMapping("/rendezvous/create")
    public String showCreateForm(@AuthenticationPrincipal UserDetails userDetails,
                                 Model model,
                                 RedirectAttributes redirect) {

        if (userDetails == null) return "redirect:/login";

        Utilisateur utilisateur = utilisateurRepository.findByEmail(userDetails.getUsername())
                .orElse(null);

        Patient patient = patientRepository.findByUtilisateur(utilisateur);

        if (!profilMedicalComplet(patient)) {
            redirect.addFlashAttribute("warning",
                    "Veuillez compléter votre profil médical avant de prendre un rendez-vous.");
            return "redirect:/mon-espace/profil-medical";
        }

        model.addAttribute("patient", patient);
        model.addAttribute("rendezVous", new RendezVous());

        return "Patients/rendezVousPatientCreate";
    }

    @PostMapping("/rendezvous/save")
    public String saveRendezVous(@ModelAttribute RendezVous rendezVous, Principal principal, RedirectAttributes redirect) {

        Utilisateur user = utilisateurRepository.findByEmail(principal.getName()).orElse(null);
        if (user == null) {
            redirect.addFlashAttribute("error", "Utilisateur introuvable.");
            return "redirect:/login";
        }

        Patient patient = patientRepository.findByUtilisateur(user);
        if (patient == null) {
            redirect.addFlashAttribute("error", "Votre profil patient est incomplet.");
            return "redirect:/mon-espace/profil-medical";
        }

        rendezVous.setPatient(patient);
        rendezVous.setStatut("EN_ATTENTE");

        rendezVousRepository.save(rendezVous);

        redirect.addFlashAttribute("success", "Rendez-vous créé avec succès !");
        return "redirect:/mon-espace";
    }

    @GetMapping("/rendezvous/delete/{id}")
    public String supprimerRendezVous(@PathVariable Long id,
                                      Principal principal,
                                      RedirectAttributes redirectAttributes) {

        Optional<RendezVous> rdvOpt = rendezVousRepository.findById(id);

        if (rdvOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Rendez-vous introuvable.");
            return "redirect:/mon-espace";
        }

        RendezVous rdv = rdvOpt.get();

        Utilisateur utilisateur = utilisateurRepository.findByEmail(principal.getName())
                .orElse(null);
        Patient patient = patientRepository.findByUtilisateur(utilisateur);

        if (!rdv.getPatient().getId().equals(patient.getId())) {
            redirectAttributes.addFlashAttribute("error",
                    "Action non autorisée.");
            return "redirect:/mon-espace";
        }

        rendezVousRepository.delete(rdv);

        redirectAttributes.addFlashAttribute("success",
                "Rendez-vous supprimé avec succès.");

        return "redirect:/mon-espace";
    }
}
