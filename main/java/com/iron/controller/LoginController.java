package com.iron.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.iron.entity.User;
import com.iron.repository.UserRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginCheck(@RequestParam String username, 
                            @RequestParam String password, 
                            HttpServletRequest request, 
                            Model model) {

        // 1. Check user in DB
        User user = userRepository.findByUsernameAndPassword(username, password);

        if (user == null) {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }

        // 2. CREATE SESSION (This is the most important part)
        // This stores the username in the server's memory so other controllers can see it
        HttpSession session = request.getSession();
        session.setAttribute("loggedInUser", user.getUsername());
        session.setAttribute("role", user.getRole());

        // 3. ROLE BASED REDIRECT
        // Use "redirect:" so the browser URL updates to /admin or /worker
        if ("ADMIN".equalsIgnoreCase(user.getRole())) {
            return "redirect:/admin"; 
        } else if ("WORKER".equalsIgnoreCase(user.getRole())) {
            return "redirect:/worker/home"; 
        } else {
            model.addAttribute("error", "Invalid role assigned to user");
            return "login";
        }
    }
}