package com.example.emailservice;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.AbstractAggregateRoot;

import java.time.LocalDateTime;

@Entity
@Table(name = "email_logs")
@Data
public class EmailLog{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long receiverUserId;

    private String receiverEmail;

    private String subject;

    private LocalDateTime sentAt;
    
    @PrePersist
    public void prePersist() {
        this.sentAt = LocalDateTime.now();
    }

    public static EmailLog createLog(Long receiverUserId, String receiverEmail, String subject){
        EmailLog emailLog = new EmailLog();
        emailLog.receiverUserId = receiverUserId;
        emailLog.receiverEmail = receiverEmail;
        emailLog.subject = subject;
        return emailLog;
    }
}