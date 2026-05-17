package com.globaltution.math_tution_hub.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Group {
    private Long id;
    private String name;
    private Long teacherId;
    private LocalDateTime createdAt;
    
    // For UI display
    private String teacherName;
}
