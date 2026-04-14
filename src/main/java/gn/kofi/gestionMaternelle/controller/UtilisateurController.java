package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.enums.Role;
import gn.kofi.gestionMaternelle.service.UtilisateurService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

@Controller
@RequestMapping("/admin/utilisateurs")
public class UtilisateurController {

    private final UtilisateurService utilisateurService;
    private final PasswordEncoder passwordEncoder;

    // Chemin pour l’upload des photos
    private final String UPLOAD_DIR = "C:/Users/TALL/Documents/workspace-spring-tool-suite-4-4.26.0.RELEASE/GestionMaternelle/uploads/profils/";

    public UtilisateurController(UtilisateurService utilisateurService, PasswordEncoder passwordEncoder) {
        this.utilisateurService = utilisateurService;
        this.passwordEncoder = passwordEncoder;
    }

    // Liste des utilisateurs
    @GetMapping
    public String index(Model model) {
        model.addAttribute("utilisateurs", utilisateurService.findAll());
        return "Utilisateurs/utilisateurIndex";
    }

    // Formulaire création
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        model.addAttribute("roles", Arrays.asList(Role.values()));
        return "Utilisateurs/utilisateurCreate";
    }

    // Enregistrement nouvel utilisateur
    @PostMapping("/save")
    public String save(@ModelAttribute("utilisateur") Utilisateur utilisateur,
                       @RequestParam("photo") MultipartFile photoFile) {

        // Hachage mot de passe
        if (utilisateur.getMotDePasse() != null && !utilisateur.getMotDePasse().isEmpty()) {
            utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
        }

        // Upload photo si envoyée
        if (photoFile != null && !photoFile.isEmpty()) {
            try {
                File dir = new File(UPLOAD_DIR);
                if (!dir.exists()) dir.mkdirs();

                String fileName = System.currentTimeMillis() + "_" + photoFile.getOriginalFilename();
                photoFile.transferTo(new File(UPLOAD_DIR + fileName));

                utilisateur.setPhotoUrl(fileName);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        utilisateurService.save(utilisateur);
        return "redirect:/admin/utilisateurs";
    }

    // Détails utilisateur
    @GetMapping("/details/{id}")
    public String details(@PathVariable Long id, Model model) {
        Utilisateur utilisateur = utilisateurService.findById(id).orElse(null);
        if (utilisateur == null) return "redirect:/admin/utilisateurs";

        model.addAttribute("utilisateur", utilisateur);
        return "Utilisateurs/utilisateurDetails";
    }

    // Formulaire édition
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Utilisateur utilisateur = utilisateurService.findById(id).orElse(null);
        if (utilisateur == null) return "redirect:/admin/utilisateurs";

        model.addAttribute("utilisateur", utilisateur);
        model.addAttribute("roles", Arrays.asList(Role.values()));
        return "Utilisateurs/utilisateurEdit";
    }

    // Mise à jour utilisateur + gestion image + mot de passe
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @ModelAttribute("utilisateur") Utilisateur utilisateurForm,
                         @RequestParam(value = "photo", required = false) MultipartFile photoFile) {

        Utilisateur existingUser = utilisateurService.findById(id).orElse(null);
        if (existingUser == null) return "redirect:/admin/utilisateurs";

        // --- Champs utilisateur ---
        existingUser.setNom(utilisateurForm.getNom());
        existingUser.setPrenom(utilisateurForm.getPrenom());
        existingUser.setEmail(utilisateurForm.getEmail());
        existingUser.setTelephone(utilisateurForm.getTelephone());

        // --- Rôle : ne change que si l’utilisateur sélectionne un nouveau rôle ---
        if (utilisateurForm.getRole() != null) {
            existingUser.setRole(utilisateurForm.getRole());
        }

        // --- Mot de passe : garder l'ancien si vide ---
        if (utilisateurForm.getMotDePasse() != null && !utilisateurForm.getMotDePasse().isEmpty()) {
            existingUser.setMotDePasse(passwordEncoder.encode(utilisateurForm.getMotDePasse()));
        }

        // --- Gestion photo ---
        if (photoFile != null && !photoFile.isEmpty()) {
            try {
                File dir = new File(UPLOAD_DIR);
                if (!dir.exists()) dir.mkdirs();

                String fileName = System.currentTimeMillis() + "_" + photoFile.getOriginalFilename();
                photoFile.transferTo(new File(UPLOAD_DIR + fileName));

                existingUser.setPhotoUrl(fileName);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        utilisateurService.save(existingUser);
        return "redirect:/admin/utilisateurs";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        utilisateurService.delete(id);
        return "redirect:/admin/utilisateurs";
    }
}
