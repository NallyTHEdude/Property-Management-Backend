package com.management.user.service;

import com.management.user.dto.UserRequestDTO;
import com.management.user.dto.UserResponseDTO;
import com.management.user.enums.UserRole;
import com.management.user.exception.EmailAlreadyExistsException;
import com.management.user.exception.PhoneNumberAlreadyExistsException;
import com.management.user.exception.UserNotFoundException;
import com.management.user.mapper.UserMapper;
import com.management.user.model.User;
import com.management.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    // ----- Endpoint Functions -----
    public UserResponseDTO getUserById(UUID id) {
        User existingUser =  userRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException("User not found with ID: " + id)
        );

        if(existingUser.getDeletedAt() != null ) {
            throw new UserNotFoundException("User not found with ID: " + id);
        }

        return UserMapper.toDto(existingUser);
    }

    public UserResponseDTO createTenant(UserRequestDTO userRequestDTO) {
        return this.createUserHelper(userRequestDTO, UserRole.TENANT);
    }

    public UserResponseDTO createOwner(UserRequestDTO userRequestDTO) {
        return this.createUserHelper(userRequestDTO, UserRole.OWNER);
    }


    // ----- Helper functions -----
    private UserResponseDTO createUserHelper(UserRequestDTO userRequestDTO, UserRole userRole) {
        if(userRepository.existsByEmail(userRequestDTO.getEmail())) {
            throw new EmailAlreadyExistsException("User already exists with this email: " + userRequestDTO.getEmail());
        }

        if(userRepository.existsByPhoneNumber(userRequestDTO.getPhoneNumber())) {
            throw new PhoneNumberAlreadyExistsException("User already exists with this phone number: "+ userRequestDTO.getPhoneNumber());
        }

        User newUser = UserMapper.toModel(userRequestDTO);
        newUser.setRole(userRole);
        userRepository.save(newUser);

        return UserMapper.toDto(newUser);
    }

}
