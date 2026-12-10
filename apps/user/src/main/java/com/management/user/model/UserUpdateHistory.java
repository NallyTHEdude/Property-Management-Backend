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

    // ----- Pre And Post Entity Functions -----
    @PrePersist
    protected void onCreate() {
        this.recordedAt = Instant.now();
    }
}
