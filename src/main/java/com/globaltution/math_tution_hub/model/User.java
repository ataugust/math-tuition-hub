package com.globaltution.math_tution_hub.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data               // Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor  // Generates a no-argument constructor: new User()
@AllArgsConstructor // Generates a constructor with all fields
public class User {
    private Long id;
    private String name;
    private String email;
    private String password;
    private String role;        // "TEACHER" or "STUDENT"
    private LocalDateTime createdAt;
}