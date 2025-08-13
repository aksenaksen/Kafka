package com.example.emailconsumer;

import com.example.shared.EmailSendMessage;
import com.example.shared.JsonUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailConsumerService {

    private static final String TOPIC = "email.send";
    private static final String groupId = "email-send-group";

    @KafkaListener(
            topics = TOPIC,
            groupId = groupId
    )
    public void consume(String message){
        log.info("Message received: {} topic : {}",message,TOPIC);

        EmailSendMessage emailSendMessage = JsonUtil.jsonToObject(message,EmailSendMessage.class);

        log.info("Desirialize Object: {}",emailSendMessage.toString());
    }

}