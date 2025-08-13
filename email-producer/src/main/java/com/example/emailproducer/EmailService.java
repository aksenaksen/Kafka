package com.example.emailproducer;

import com.example.shared.EmailSendMessage;
import com.example.shared.JsonUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final String TOPIC = "email.send";

    public void sendEmail(SendEmailRequestDto request) {
        EmailSendMessage message = new EmailSendMessage(
                request.getFrom(),  request.getTo(), request.getSubject(), request.getBody()
        );

        kafkaTemplate.send(TOPIC, JsonUtil.objectToJson(message));
    }

}