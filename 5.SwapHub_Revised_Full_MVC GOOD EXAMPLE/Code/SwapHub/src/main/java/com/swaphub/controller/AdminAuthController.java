package com.swaphub.controller;

import com.swaphub.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminAuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String loginPage() { return "admin/admin-login"; }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session, Model model) {
        return userRepository.findByUsername(username)
            .filter(u -> "ADMIN".equals(u.getRole()))
            .filter(u -> passwordEncoder.matches(password, u.getPassword()))
            .map(u -> { session.setAttribute("admin", u); return "redirect:/admin/dashboard"; })
            .orElseGet(() -> { model.addAttribute("error", "Invalid admin credentials"); return "admin/admin-login"; });
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("admin");
        return "redirect:/admin/login";
    }
}
