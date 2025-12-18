package com.clinic.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "patients")
@Data
@NoArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /* ================= BASIC IDENTIFICATION ================= */
    @Column(nullable = false)
    private String fullName; // Replaced firstName and lastName

    @Column(unique = true)
    private String patientCode; // e.g. P001

    private String gender;

    private LocalDate dateOfBirth;

    /* ================= CONTACT INFORMATION ================= */
    private String phone;

    private String email;

    private String address;

    /* ================= MEDICAL INFORMATION ================= */
    private String bloodGroup;

    private String allergies;

    /* ================= EMERGENCY CONTACT ================= */
    private String emergencyContactName;

    private String emergencyContactPhone;
}
