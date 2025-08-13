package com.example.emailconsumer;

import com.example.shared.EmailSendMessage;
import com.example.shared.JsonUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailConsumerService {

    private static final String TOPIC = "email.send";
    private static final String groupId = "email-send-group";

    @KafkaListener(
            topics = TOPIC,
            groupId = groupId,
            concurrency = "3"
    )
    @RetryableTopic(
            attempts = "5",
            backoff = @Backoff( delay = 1000, multiplier = 2),
            dltTopicSuffix = ".dlt"
    )
    public void consume(String message){
        log.info("Message received: {} topic : {}",message,TOPIC);

        EmailSendMessage emailSendMessage = JsonUtil.jsonToObject(message,EmailSendMessage.class);

        if(emailSendMessage.getTo().equals("fail@email")){
            log.error("Email Send Failed");
            throw new RuntimeException("처리 실패 재시도");
        }

        try
        {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


        log.info("Desirialize Object: {}",emailSendMessage.toString());
    }

}