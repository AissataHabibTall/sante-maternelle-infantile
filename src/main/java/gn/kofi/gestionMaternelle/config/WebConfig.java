package gn.kofi.gestionMaternelle.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        registry.addResourceHandler("/uploads/profils/**")
                .addResourceLocations("file:C:/Users/TALL/Documents/workspace-spring-tool-suite-4-4.26.0.RELEASE/GestionMaternelle/uploads/profils/");
    }
}
