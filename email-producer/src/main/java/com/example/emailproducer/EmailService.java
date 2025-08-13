package com.example.emailproducer;

import com.example.shared.EmailSendMessage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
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

        kafkaTemplate.send(TOPIC, objectToJson(message));
    }

    public String objectToJson(Object object) {
        ObjectMapper mapper = new ObjectMapper();
        String json;
        try {
            json = mapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Json변환 실패");
        }
        return json;
    }

}