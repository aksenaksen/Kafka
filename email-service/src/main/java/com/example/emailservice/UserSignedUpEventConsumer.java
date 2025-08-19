package com.example.emailservice;

import com.example.shared.JsonUtil;
import com.example.shared.event.UserSignedUpEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserSignedUpEventConsumer {
  private final EmailLogRepository emailLogRepository;

	@KafkaListener(
      topics = "user.signed-up",
      groupId = "email-service"
  )
    @RetryableTopic(
            attempts = "5",
            backoff = @Backoff(delay = 1000, multiplier = 2),
            dltTopicSuffix = ".dlt"
    )
  public void consume(String message) throws InterruptedException {
    System.out.println("Received message: " + message);
    UserSignedUpEvent userSignedUpEvent = JsonUtil.jsonToObject(message, UserSignedUpEvent.class);

    // 실제 이메일 발송 로직은 생략
    String receiverEmail = userSignedUpEvent.getEmail();
    String subject = userSignedUpEvent.getName() + "님, 회원 가입을 축하드립니다!";
    Thread.sleep(3000); // 이메일 발송에 3초 정도 시간이 걸리는 걸 가정
    System.out.println("이메일 발송 완료");
    EmailLog emailLog = EmailLog.createLog(
              userSignedUpEvent.getUserId(),
              receiverEmail,
              subject
      );

      emailLogRepository.save(emailLog);

    }
}
