package com.management.user.controller;

import com.management.user.dto.UserRequestDTO;
import com.management.user.dto.UserResponseDTO;
import com.management.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/tenant")
    public ResponseEntity<UserResponseDTO> createTenant(@Valid @RequestBody UserRequestDTO userRequestDTO) {
        UserResponseDTO newTenant = userService.createTenant(userRequestDTO);
        return ResponseEntity.ok().body(newTenant);
    }

    @PostMapping("/owner")
    public ResponseEntity<UserResponseDTO> createOwner(@Valid @RequestBody UserRequestDTO userRequestDTO) {
        UserResponseDTO newOwner = userService.createOwner(userRequestDTO);
        return ResponseEntity.ok().body(newOwner);
    }
}
