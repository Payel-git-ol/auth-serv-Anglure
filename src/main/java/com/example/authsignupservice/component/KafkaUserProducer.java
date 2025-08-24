package com.example.authsignupservice.component;

import com.example.authsignupservice.dto.UserCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaUserProducer {
    private final KafkaTemplate<String, UserCreatedEvent> kafkaTemplate;

    public KafkaUserProducer(KafkaTemplate<String, UserCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendUserCreatedEvent(UserCreatedEvent event) {
        this.kafkaTemplate.send("user.created", event);
    }
}
