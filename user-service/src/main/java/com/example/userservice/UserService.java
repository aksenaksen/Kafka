package com.example.userservice;

import com.example.shared.JsonUtil;
import com.example.shared.event.UserSignedUpEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public void signUp(SignUpRequestDto signUpRequestDto) {
        // 회원 가입한 사용자 정보 DB에 저장
        User user = new User(
                signUpRequestDto.getEmail(),
                signUpRequestDto.getName(),
                signUpRequestDto.getPassword()
        );
        User savedUser = userRepository.save(user);
        UserSignedUpEvent userSignedUpEvent = new UserSignedUpEvent(
                savedUser.getId(),
                savedUser.getEmail(),
                savedUser.getName()
        );
        kafkaTemplate.send("user.signed-up", JsonUtil.objectToJson(userSignedUpEvent));
    }
}