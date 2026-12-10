package com.management.user.mapper;

import com.management.user.dto.UserRequestDTO;
import com.management.user.dto.UserResponseDTO;
import com.management.user.model.User;

public class UserMapper {
    public static UserResponseDTO toDto(User user) {
        UserResponseDTO userResponseDTO = new UserResponseDTO();
        userResponseDTO.setId(user.getId().toString());
        userResponseDTO.setName(user.getName());
        userResponseDTO.setEmail(user.getEmail());
        userResponseDTO.setPhoneNumber(user.getPhoneNumber());
        userResponseDTO.setRole(user.getRole());
        userResponseDTO.setEmailVerified(user.isEmailVerified());
        userResponseDTO.setCreatedAt(user.getCreatedAt());
        return userResponseDTO;
    }

    public static User toModel(UserRequestDTO userRequestDTO) {
        User user = new User();
        user.setName(userRequestDTO.getName());
        user.setEmail(userRequestDTO.getEmail());
        user.setPhoneNumber(userRequestDTO.getPhoneNumber());
        user.setRole(userRequestDTO.getRole());
        return user;
    }
}
