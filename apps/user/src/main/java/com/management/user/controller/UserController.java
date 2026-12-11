package com.management.user.controller;

import com.management.user.dto.UserRequestDTO;
import com.management.user.dto.UserResponseDTO;
import com.management.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Controller
@RequestMapping("/user")
@Tag(name = "Users", description = "API endpoint to create and manage Users of 2 roles named 'TENANTS' and 'OWNERS' ")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ----- Endpoints -----
    @GetMapping("/{id}")
    @Operation(summary = "Get user by id")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable UUID id) {
        UserResponseDTO existingUser = userService.getUserById(id);
        return ResponseEntity.ok().body(existingUser);
    }

    @PostMapping("/tenant")
    @Operation(summary = "Create user with role='TENANT'")
    public ResponseEntity<UserResponseDTO> createTenant(@Valid @RequestBody UserRequestDTO userRequestDTO) {
        UserResponseDTO newTenant = userService.createTenant(userRequestDTO);
        return ResponseEntity.ok().body(newTenant);
    }

    @PostMapping("/owner")
    @Operation(summary = "Create user with rolw='OWNER'")
    public ResponseEntity<UserResponseDTO> createOwner(@Valid @RequestBody UserRequestDTO userRequestDTO) {
        UserResponseDTO newOwner = userService.createOwner(userRequestDTO);
        return ResponseEntity.ok().body(newOwner);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update user by their id")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable UUID id, @Validated({Default.class}) @RequestBody UserRequestDTO userRequestDTO) {
        UserResponseDTO updatedUser = userService.updateUser(id, userRequestDTO);
        return ResponseEntity.ok().body(updatedUser);
    }

    //TODO: ADD UPDATE AND DELETE USERS
}
