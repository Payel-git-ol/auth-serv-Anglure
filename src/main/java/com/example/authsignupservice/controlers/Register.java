package com.example.authsignupservice.controlers;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Register {
    @GetMapping("/")
    public String RegisterGet() {
        return "Register";
    }

    public static String Useremail;
    public static String Password;

    @PostMapping("/")
    public String handleRegister(@RequestParam String useremail, @RequestParam String password, HttpSession session)
    {
        session.setAttribute("useremail", useremail);
        session.setAttribute("password", password);
        return "redirect:/username";
    }
}