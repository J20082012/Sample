package com.swaphub.controller;

import com.swaphub.model.User;
import com.swaphub.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @GetMapping("/login")
    public String loginPage() { return "login"; }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session, Model model) {
        Optional<User> userOpt = userService.findByUsername(username);
        org.springframework.security.crypto.password.PasswordEncoder pe = new BCryptPasswordEncoder();
        if (userOpt.isPresent() && pe.matches(password, userOpt.get().getPassword())) {
            session.setAttribute("user", userOpt.get());
            return "redirect:/profile";
        }
        model.addAttribute("error", "Invalid username or password");
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() { return "register"; }

    @PostMapping("/register")
    public String doRegister(@RequestParam String username,
                             @RequestParam String password,
                             Model model) {
        if (userService.findByUsername(username).isPresent()) {
            model.addAttribute("error", "Username already exists");
            return "register";
        }
        userService.register(username, password);
        return "redirect:/login";
    }

    @GetMapping("/profile")
    public String profile() { return "profile"; }
}
