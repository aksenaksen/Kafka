package com.example.shared;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonUtil {
    
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    private JsonUtil() {
        // 유틸리티 클래스 생성자 방지
    }
    
    public static String objectToJson(Object object) {
        try {
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("JSON 직렬화 실패: " + object.getClass().getSimpleName(), e);
        }
    }
    
    public static <T> T jsonToObject(String json, Class<T> clazz) {
        try {
            return objectMapper.readValue(json, clazz);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("JSON 역직렬화 실패: " + clazz.getSimpleName(), e);
        }
    }
    
    public static ObjectMapper getObjectMapper() {
        return objectMapper;
    }
}