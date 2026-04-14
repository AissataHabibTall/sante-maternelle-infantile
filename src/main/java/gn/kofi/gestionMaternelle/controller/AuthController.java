package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.enums.Role;
import gn.kofi.gestionMaternelle.repository.UtilisateurRepository;
import gn.kofi.gestionMaternelle.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PatientService patientService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Page de connexion
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Page d'inscription
    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    // Traitement du formulaire d'inscription
    @PostMapping("/register")
    public String registerUser(@ModelAttribute("utilisateur") Utilisateur utilisateur,
                               @RequestParam("confirmMotDePasse") String confirmMotDePasse,
                               BindingResult result) {

        // Erreur dans le formulaire
        if (result.hasErrors()) {
            return "register";
        }

        // Vérification du mot de passe
        if (utilisateur.getMotDePasse() == null ||
                !utilisateur.getMotDePasse().equals(confirmMotDePasse)) {

            return "redirect:/register?error=password_mismatch";
        }

        // Encodage du mot de passe
        utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));

        // Forcer le rôle PATIENT
        utilisateur.setRole(Role.PATIENT);

        // Enregistrer l'utilisateur
        Utilisateur savedUser = utilisateurRepository.save(utilisateur);

        // Créer automatiquement un Patient lié
        patientService.creerPatientPourUtilisateur(savedUser);

        return "redirect:/login?success";
    }
}
