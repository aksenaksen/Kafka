package com.example.shared.event;

public class UserSignedUpEvent {
 private Long userId;
 private String email;
 private String name;
 
 // 기본 생성자 (JSON 역직렬화용)
 public UserSignedUpEvent() {
 }
 
 public UserSignedUpEvent(Long userId, String email, String name) {
 this.userId = userId;
 this.email = email;
 this.name = name;
 }
 public Long getUserId() {
 return userId;
 }
 public String getEmail() { 
   return email;
 }
 public String getName() {
   return name;
 }
 
 // Setter 메서드들 (JSON 역직렬화용)
 public void setUserId(Long userId) {
   this.userId = userId;
 }
 
 public void setEmail(String email) {
   this.email = email;
 }
 
 public void setName(String name) {
   this.name = name;
 }
}