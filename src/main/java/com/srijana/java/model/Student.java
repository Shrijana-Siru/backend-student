package com.srijana.java.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data // Generates getters, setters, etc.
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "FirstName is required.")
    private String firstName;

    @NotBlank(message = "LastName is required.")
    private String lastName;

    @NotBlank(message = "Email is required.")
    private String email;

    @NotBlank(message = "Phone Number is required.")
    private String phone;

    @NotNull(message = "Full Marks is required.")
    private Long fullMarks;

    @NotNull(message = "Pass Marks is required.")
    private Long passMarks;

    @NotNull(message = "Obtained Marks is required.")
    private Long obtainedMarks;
}

