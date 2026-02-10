package com.digis01.PracticaAcceso.RestController;

import com.digis01.PracticaAcceso.JPA.Usuario;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;


public class AuthRestController {
    @GetMapping("/login")
    public String showLoginForm(Model model, @ModelAttribute("status") String status) {
        model.addAttribute("status", status);
        return "Login";
    }

    @GetMapping("/login/registro")
    public String createAccount(Model model) {
        model.addAttribute("usuario",new Usuario());
        return "Registro";
    }
    
}
