package com.example.authsignupservice.controlers;

import com.example.authsignupservice.component.KafkaUserProducer;
import com.example.authsignupservice.dto.UserCreatedEvent;
import com.example.authsignupservice.model.Postgres;
import com.example.authsignupservice.model.repository.PostgresRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserNameController {
    private final PostgresRepository postgresRepository;
    private final KafkaUserProducer kafkaUserProducer;

    @Autowired
    public UserNameController(PostgresRepository postgresRepository,  KafkaUserProducer kafkaUserProducer) {
        this.postgresRepository = postgresRepository;
        this.kafkaUserProducer = kafkaUserProducer;
    }


    @GetMapping("/username")
    public String getUserNamePage() {
        return "UserName";
    }

    @PostMapping("/username")
    public String submitUserName(@RequestParam String username, @RequestParam String region, HttpSession session, Model model)
    {
        try {
            String email = (String) session.getAttribute("useremail");
            String password = (String) session.getAttribute("password");

            if (email == null || password == null) {
                model.addAttribute("error", "Сессия истекла. Пожалуйста, начните регистрацию заново.");
                return "Error";
            }

            Postgres user = new Postgres();
            user.setUserEmail(email);
            user.setPassword(password);
            user.setUserName(username);
            user.setRegion(region);

            postgresRepository.save(user);

            UserCreatedEvent event = new UserCreatedEvent(user.getId(), user.getUserName());
            kafkaUserProducer.sendUserCreatedEvent(event);

            return "redirect:/chat"; // или куда ты хочешь
        } catch (Exception e) {
            model.addAttribute("error", "Ошибка при сохранении: " + e.getMessage());
            return "Error";
        }
    }

}
