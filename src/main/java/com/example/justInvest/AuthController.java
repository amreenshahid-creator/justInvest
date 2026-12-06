package com.example.justInvest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.security.GeneralSecurityException;

@Controller
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("form", new Problem3a());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("form") Problem3a form, Model model) {
        try {
            String error = authService.register(form);

            if (error != null) {
                model.addAttribute("error", error);
            } else {
                model.addAttribute("success", "Registration Complete!");
            }

        } catch (IllegalArgumentException e) {
            model.addAttribute("error", "Invalid username or username already exists.");

        } catch (IOException | GeneralSecurityException e) {
            model.addAttribute("error", "Unable to complete registration.");

        } finally {
            form.setPassword(null);
        }
        return "register";
    }
}