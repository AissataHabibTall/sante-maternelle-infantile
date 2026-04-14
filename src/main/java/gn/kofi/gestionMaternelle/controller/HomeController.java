package gn.kofi.gestionMaternelle.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller  // <-- Obligatoire
public class HomeController {

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard"; // doit correspondre à dashboard.html dans templates
    }

    //@GetMapping("/login")
    //public String login() {
        //return "login"; // doit correspondre à login.html
    //}
}
