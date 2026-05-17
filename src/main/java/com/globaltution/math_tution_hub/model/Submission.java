package com.globaltution.math_tution_hub.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Submission {
    private Long id;
    private Long homeworkId;
    private Long studentId;
    private String status; // 'PENDING' or 'SUBMITTED'
    private LocalDateTime submittedAt;
}
