package com.globaltution.math_tution_hub.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Homework {
    private Long id;
    private String title;
    private String description;
    private String imageUrl;
    private Long teacherId;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
}
