package com.ironlady.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "leads")
@Data
public class Lead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String program;
    private String status;
    private String notes;
    private String leadSource; // e.g., LinkedIn, Webinar, Website
    private String priority;   // High, Medium, Low (Automated based on program)
    private String lastFollowUpDate;
}
