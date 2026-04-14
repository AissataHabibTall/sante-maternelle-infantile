package gn.kofi.gestionMaternelle.controller;

import gn.kofi.gestionMaternelle.entities.Message;
import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.service.MessageService;
import gn.kofi.gestionMaternelle.service.UtilisateurService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin/messages")
public class MessageController {

    private final MessageService messageService;
    private final UtilisateurService utilisateurService;

    public MessageController(MessageService messageService, UtilisateurService utilisateurService) {
        this.messageService = messageService;
        this.utilisateurService = utilisateurService;
    }

    // Liste des messages
    @GetMapping
    public String index(Model model) {
        List<Message> messages = messageService.findAll();
        model.addAttribute("messages", messages);
        return "Messages/messageIndex";
    }

    // Formulaire de création
    @GetMapping("/create")
    public String create(Model model) {
        Message message = new Message();
        List<Utilisateur> utilisateurs = utilisateurService.findAll();

        model.addAttribute("message", message);
        model.addAttribute("utilisateurs", utilisateurs);
        return "Messages/messageCreate";
    }

    // Enregistrement
    @PostMapping("/save")
    public String save(@ModelAttribute("message") Message message) {
        messageService.save(message);
        return "redirect:/admin/messages";
    }

    // Détails d’un message
    @GetMapping("/details/{id}")
    public String details(@PathVariable Long id, Model model) {
        Optional<Message> message = messageService.findById(id);
        if (message.isPresent()) {
            model.addAttribute("message", message.get());
            return "Messages/messageDetails";
        }
        return "redirect:/admin/messages";
    }

    // Formulaire d’édition
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Optional<Message> message = messageService.findById(id);
        if (message.isPresent()) {
            List<Utilisateur> utilisateurs = utilisateurService.findAll();
            model.addAttribute("message", message.get());
            model.addAttribute("utilisateurs", utilisateurs);
            return "Messages/messageEdit";
        }
        return "redirect:/admin/messages";
    }

    // Mise à jour
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("message") Message message) {
        message.setId(id);
        messageService.save(message);
        return "redirect:/admin/messages";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        messageService.delete(id);
        return "redirect:/admin/messages";
    }
}
