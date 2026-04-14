package gn.kofi.gestionMaternelle.entities;

import gn.kofi.gestionMaternelle.entities.Utilisateur;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class UtilisateurDetails implements UserDetails {

    private final Utilisateur utilisateur;

    public UtilisateurDetails(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // On ajoute "ROLE_" car Spring Security attend ce format
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + utilisateur.getRole().name()));
    }

    @Override
    public String getPassword() {
        return utilisateur.getMotDePasse();
    }

    @Override
    public String getUsername() {
        return utilisateur.getEmail();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // à personnaliser si tu veux gérer la date d’expiration
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // à personnaliser si tu veux gérer le blocage
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // idem pour les credentials expirés
    }

    @Override
    public boolean isEnabled() {
        return true; // tu peux ajouter un champ "actif" dans ta table si besoin
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }
}
