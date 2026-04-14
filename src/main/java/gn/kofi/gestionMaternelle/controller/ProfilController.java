package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.security.Principal;
import java.util.Optional;

@Controller
@RequestMapping("/profil")
public class ProfilController {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ 1️⃣ Afficher le profil
    @GetMapping
    public String afficherProfil(Model model, Principal principal) {
        if (principal == null) {
            model.addAttribute("utilisateur", null);
            return "profil";
        }

        String email = principal.getName();
        Optional<Utilisateur> utilisateurOpt = utilisateurRepository.findByEmail(email);
        model.addAttribute("utilisateur", utilisateurOpt.orElse(null));

        return "profil";
    }

    // ✅ 2️⃣ Page d’édition
    @GetMapping("/edit")
    public String editProfil(Model model, Principal principal) {
        if (principal == null) return "redirect:/login";

        String email = principal.getName();
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email).orElse(null);
        model.addAttribute("utilisateur", utilisateur);

        return "profilEdit";
    }

    // ✅ 3️⃣ Mise à jour du profil (photo + infos + mot de passe)
    @PostMapping("/update")
    public String updateProfil(@ModelAttribute Utilisateur utilisateur,
                               @RequestParam(value = "photoFile", required = false) MultipartFile photoFile,
                               Principal principal) throws IOException {

        if (principal == null) return "redirect:/login";

        String email = principal.getName();
        Utilisateur existant = utilisateurRepository.findByEmail(email).orElse(null);

        if (existant != null) {
            existant.setNom(utilisateur.getNom());
            existant.setPrenom(utilisateur.getPrenom());
            existant.setTelephone(utilisateur.getTelephone());

            // 📸 Gestion de la photo
            if (photoFile != null && !photoFile.isEmpty()) {
                String uploadDir = System.getProperty("user.dir") + "/src/main/resources/static/uploads/profils/";
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                String fileName = System.currentTimeMillis() + "_" + photoFile.getOriginalFilename();
                File destination = new File(uploadDir + fileName);
                photoFile.transferTo(destination);

                // Enregistre le chemin relatif pour l’affichage
                existant.setPhotoUrl("/uploads/profils/" + fileName);
            }

            // 🔐 Encodage du mot de passe uniquement s’il a changé
            if (utilisateur.getMotDePasse() != null && !utilisateur.getMotDePasse().isEmpty()) {
                existant.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
            }

            utilisateurRepository.save(existant);
        }

        return "redirect:/profil";
    }

    // ✅ 4️⃣ Changement du mot de passe
    @PostMapping("/change-password")
    public String changePassword(@RequestParam("oldPassword") String oldPassword,
                                 @RequestParam("newPassword") String newPassword,
                                 @RequestParam("confirmPassword") String confirmPassword,
                                 Model model, Principal principal) {

        if (principal == null) return "redirect:/login";

        String email = principal.getName();
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email).orElse(null);

        if (utilisateur == null) return "redirect:/profil";

        if (!newPassword.equals(confirmPassword)) {
            model.addAttribute("error", "Les mots de passe ne correspondent pas !");
            model.addAttribute("utilisateur", utilisateur);
            return "profil";
        }

        if (!passwordEncoder.matches(oldPassword, utilisateur.getMotDePasse())) {
            model.addAttribute("error", "Ancien mot de passe incorrect !");
            model.addAttribute("utilisateur", utilisateur);
            return "profil";
        }

        utilisateur.setMotDePasse(passwordEncoder.encode(newPassword));
        utilisateurRepository.save(utilisateur);

        model.addAttribute("success", "Mot de passe mis à jour avec succès !");
        model.addAttribute("utilisateur", utilisateur);
        return "profil";
    }

    // ✅ 5️⃣ Changement d’adresse e-mail
    @PostMapping("/change-email")
    public String changeEmail(@RequestParam("oldEmail") String oldEmail,
                              @RequestParam("newEmail") String newEmail,
                              @RequestParam("confirmEmail") String confirmEmail,
                              Model model, Principal principal) {

        if (principal == null) return "redirect:/login";

        String email = principal.getName();
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email).orElse(null);

        if (utilisateur == null) return "redirect:/profil";

        if (!newEmail.equals(confirmEmail)) {
            model.addAttribute("error", "Les nouvelles adresses e-mail ne correspondent pas !");
            model.addAttribute("utilisateur", utilisateur);
            return "profil";
        }

        if (!utilisateur.getEmail().equals(oldEmail)) {
            model.addAttribute("error", "L'ancien e-mail ne correspond pas !");
            model.addAttribute("utilisateur", utilisateur);
            return "profil";
        }

        utilisateur.setEmail(newEmail);
        utilisateurRepository.save(utilisateur);

        model.addAttribute("success", "Adresse e-mail mise à jour avec succès !");
        model.addAttribute("utilisateur", utilisateur);
        return "profil";
    }

    // ✅ 6️⃣ Suppression de compte
    @PostMapping("/delete")
    public String deleteAccount(Model model, Principal principal) {
        if (principal == null) return "redirect:/login";

        String email = principal.getName();
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email).orElse(null);

        if (utilisateur == null) return "redirect:/profil";

        try {
            utilisateurRepository.delete(utilisateur);
            return "redirect:/logout";
        } catch (Exception e) {
            model.addAttribute("error", "Impossible de supprimer le compte : des données sont encore liées à cet utilisateur.");
            model.addAttribute("utilisateur", utilisateur);
            return "profil";
        }
    }
}
