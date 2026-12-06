package com.example.justInvest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.time.LocalTime;
import java.util.Set;

@Controller
public class AuthController {
    private final AuthService authService;
    public static final String USERNAME_SESSION_ATTRIBUTE = "username";
    private final Problem1c accessControl = new Problem1c();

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

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("loginForm", new Problem4a());
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute("loginForm") Problem4a form, Model model, HttpServletRequest request) {

        try {
            PasswordRecord record = authService.login(form);

            if (record == null) {
                model.addAttribute("error", "Invalid username or password");
                return "login";
            }

            HttpSession session = request.getSession();
            request.changeSessionId();

            session.setAttribute(USERNAME_SESSION_ATTRIBUTE, record.getUsername());
            return "redirect:/permissions";

        } catch (IOException | GeneralSecurityException | IllegalArgumentException e) {
            model.addAttribute("error", "Unable to complete login");
            return "login";

        } finally {
            form.setPassword(null);
        }
    }

    @GetMapping("/permissions")
    public String showPermissions(Model model, HttpSession session) throws IOException {
        String username = (String) session.getAttribute(USERNAME_SESSION_ATTRIBUTE);

        if(username == null) {
            return "redirect:/login";
        }

        PasswordRecord record = authService.getUser(username);

        if(record == null) {
            session.invalidate();
            return "redirect:/login";
        }

        model.addAttribute("username", record.getUsername());
        model.addAttribute("role", record.getRole());

        //Restrict tellers permission visibility
        if (accessControl.hasAccess(record.getRole(), LocalTime.now())) {
            model.addAttribute("permissions", accessControl.getPermissions(record.getRole()));
        } else {
            model.addAttribute("permissions", Set.of());
            model.addAttribute("accessError", "Tellers can only access the system from 9AM-5PM");
        }
        return "permissions";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}