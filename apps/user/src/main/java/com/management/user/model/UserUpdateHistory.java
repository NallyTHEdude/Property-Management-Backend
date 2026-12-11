package com.management.user.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"userId", "version"}
                )
        }
)
public class UserUpdateHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull
    @Column(nullable = false, updatable = false)
    private UUID userId;

    @NotBlank
    @Size(max = 30)
    @Column(nullable = false, updatable = false)
    private String name;

    @NotBlank
    @Email
    @Column(nullable = false, updatable = false)
    private String email;

    @NotBlank
    @Pattern(regexp = "^[6-9]\\d{9}$")
    @Column(nullable = false, updatable = false)
    private String phoneNumber;

    @NotNull
    @Positive
    @Column(nullable = false, updatable = false)
    private Integer version;

    @NotNull
    @Column(nullable = false, updatable = false)
    private Instant recordedAt;


    // ----- Entity Functions -----
    @PrePersist
    protected void onCreate() {
        this.recordedAt = Instant.now();
    }


    // ----- Getters And Setters -----

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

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

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public Instant getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(Instant recordedAt) {
        this.recordedAt = recordedAt;
    }
}
