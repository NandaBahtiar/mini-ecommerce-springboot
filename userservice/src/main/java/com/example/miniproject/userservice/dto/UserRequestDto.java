package com.example.miniproject.userservice.dto;
import lombok.Data;
@Data
public class UserRequestDto {
    String name;
    private String email;
    private UserProfileDto userProfile;
}
