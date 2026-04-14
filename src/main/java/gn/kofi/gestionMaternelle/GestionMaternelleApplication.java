package gn.kofi.gestionMaternelle;

import gn.kofi.gestionMaternelle.entities.Utilisateur;
import gn.kofi.gestionMaternelle.enums.Role;
import gn.kofi.gestionMaternelle.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class GestionMaternelleApplication implements CommandLineRunner {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public static void main(String[] args) {
        SpringApplication.run(GestionMaternelleApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Vérifier si l'utilisateur admin existe déjà
        Utilisateur admin = utilisateurRepository.findByEmail("admin@gmail.com").orElse(null);

        if (admin == null) {
            admin = new Utilisateur();
            admin.setNom("Admin");
            admin.setPrenom("System");
            admin.setEmail("admin@gmail.com");
            admin.setTelephone("0000000000");
            admin.setRole(Role.ADMIN);
            admin.setMotDePasse(passwordEncoder.encode("admin123")); // mot de passe encodé
            utilisateurRepository.save(admin);
            System.out.println("Utilisateur admin créé : admin@gmail.com / admin123");
        } else {
            System.out.println("Utilisateur admin déjà existant");
        }
    }
}
