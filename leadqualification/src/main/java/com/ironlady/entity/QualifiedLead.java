package com.ironlady.entity;

import java.time.LocalDateTime;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Entity
@Table(name = "qualified_leads")
@Data
public class QualifiedLead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @Pattern(
        regexp = "^[6-9]\\d{9}$",
        message = "Phone number must be a valid 10-digit Indian number"
    )
    private String phone;



    private String interestedProgram;

    private String careerStage; // Student, Mid-level, Senior, CXO

    private String urgency; // Immediate, 1-3 Months, Just Exploring

    private int intentScore; // 0 - 100

    private String intentLevel; // HIGH, MEDIUM, LOW

    private String aiRecommendation;

    private String nextAction; // CALL, FOLLOW_UP, NURTURE

    private LocalDateTime createdAt;
}

