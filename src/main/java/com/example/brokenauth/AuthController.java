package com.example.brokenauth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/login")
    public ModelAndView login(@RequestParam String username, @RequestParam String password, RedirectAttributes redirectAttributes) {
        boolean success = authService.login(username, password);
        ModelAndView mav = new ModelAndView("redirect:/");
        if (!success) {
            redirectAttributes.addFlashAttribute("message", "Invalid credentials");
        }
        return mav;
    }

    @PostMapping("/register")
    public ModelAndView register(@RequestParam String username, @RequestParam String password, RedirectAttributes redirectAttributes) {
        authService.register(username, password);
        ModelAndView mav = new ModelAndView("redirect:/");
        redirectAttributes.addFlashAttribute("message", "Registration successful");
        return mav;
    }
}
