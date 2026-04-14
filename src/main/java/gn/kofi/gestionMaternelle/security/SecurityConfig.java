package gn.kofi.gestionMaternelle.security;

import gn.kofi.gestionMaternelle.service.UtilisateurDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final UtilisateurDetailsService utilisateurDetailsService;
    private final CustomSuccessHandler customSuccessHandler;

    public SecurityConfig(UtilisateurDetailsService utilisateurDetailsService,
                          CustomSuccessHandler customSuccessHandler) {
        this.utilisateurDetailsService = utilisateurDetailsService;
        this.customSuccessHandler = customSuccessHandler;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                // 🔓 Pages publiques
                .requestMatchers(
                    "/login",
                    "/register",
                    "/css/**",
                    "/js/**",
                    "/images/**",
                    "/uploads/**"
                ).permitAll()

                // 🔐 Zones protégées selon les rôles
                .requestMatchers("/admin/utilisateurs/**").hasRole("ADMIN")
                .requestMatchers("/admin/patients/**").hasAnyRole("ADMIN", "MEDECIN", "INFIRMIER")
                .requestMatchers("/admin/enfants/**").hasAnyRole("ADMIN", "MEDECIN", "INFIRMIER")
                .requestMatchers("/admin/consultations/**").hasAnyRole("ADMIN", "MEDECIN", "INFIRMIER")
                .requestMatchers("/admin/accouchements/**").hasAnyRole("ADMIN", "MEDECIN", "INFIRMIER")
                .requestMatchers("/admin/rendezvous/**").hasAnyRole("ADMIN", "MEDECIN", "INFIRMIER", "PATIENT")
                .requestMatchers("/admin/vaccinations/**").hasAnyRole("ADMIN", "MEDECIN", "INFIRMIER", "PATIENT")
                .requestMatchers("/admin/notifications/**").hasAnyRole("ADMIN", "MEDECIN", "INFIRMIER", "PATIENT")
                .requestMatchers("/admin/messages/**").hasAnyRole("ADMIN", "MEDECIN", "INFIRMIER", "PATIENT")
                .requestMatchers("/admin/statistiques/**").hasAnyRole("ADMIN", "MEDECIN")
                .requestMatchers("/mon-espace/**").hasRole("PATIENT")

                // Autres pages → authentification requise
                .anyRequest().authenticated()
            )

            // 🔑 Formulaire de connexion avec redirection par rôle
            .formLogin(form -> form
                .loginPage("/login")
                .usernameParameter("username")
                .passwordParameter("password")
                .successHandler(customSuccessHandler) // ✅ Utilise notre redirection personnalisée
                .permitAll()
            )

            // 🚪 Déconnexion
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(utilisateurDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
}
