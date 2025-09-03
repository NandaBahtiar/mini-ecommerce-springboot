package com.example.miniproject.userservice.service;

import com.example.miniproject.userservice.dto.*;
import com.example.miniproject.userservice.entity.*;
import com.example.miniproject.userservice.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public UserResponseDto createUser(UserRequestDto requestDto) {
        User user = new User();
        user.setName(requestDto.getName());
        user.setEmail(requestDto.getEmail());

        UserProfile userProfile = new UserProfile();
        userProfile.setAddress(requestDto.getUserProfile().getAddress());
        userProfile.setPhoneNumber(requestDto.getUserProfile().getPhoneNumber());

        // Set relasi dua arah
        user.setUserProfile(userProfile);
        userProfile.setUser(user);

        User savedUser = userRepository.save(user);
        return mapToUserResponseDto(savedUser);
    }

    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToUserResponseDto)
                .collect(Collectors.toList());
    }

    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return mapToUserResponseDto(user);
    }

    // Helper method untuk mapping Entity ke DTO
    private UserResponseDto mapToUserResponseDto(User user) {
        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setId(user.getId());
        responseDto.setName(user.getName());
        responseDto.setEmail(user.getEmail());

        if (user.getUserProfile() != null) {
            UserProfileDto profileDto = new UserProfileDto();
            profileDto.setAddress(user.getUserProfile().getAddress());
            profileDto.setPhoneNumber(user.getUserProfile().getPhoneNumber());
            responseDto.setUserProfile(profileDto);
        }
        return responseDto;
    }
}