package com.management.user.dto;

import com.management.user.dto.validators.CreateUserValidationGroup;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserRequestDTO {

    @NotBlank(groups = CreateUserValidationGroup.class, message = "Name is required")
    @Size(max = 30, message = "Name cannot exceed 30 characters")
    private String name;

    @NotBlank(groups = CreateUserValidationGroup.class, message = "Email cannot be blank")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(groups = CreateUserValidationGroup.class, message = "Phone number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Phone number should be valid with 10 digits")
    private String phoneNumber;


    // ----- Getters And Setters -----
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
