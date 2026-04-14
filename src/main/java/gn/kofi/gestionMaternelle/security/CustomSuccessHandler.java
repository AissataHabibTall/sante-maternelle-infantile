package gn.kofi.gestionMaternelle.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        String role = authentication.getAuthorities().iterator().next().getAuthority();

        switch (role) {
            case "ROLE_ADMIN":
                response.sendRedirect("/admin/dashboard");
                break;
            case "ROLE_PATIENT":
                response.sendRedirect("/mon-espace");
                break;
            case "ROLE_MEDECIN":
                response.sendRedirect("/medecin/dashboard");
                break;
            default:
                response.sendRedirect("/");
                break;
        }
    }
}
