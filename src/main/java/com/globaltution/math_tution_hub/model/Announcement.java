package com.globaltution.math_tution_hub.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Announcement {
    private Long id;
    private String title;
    private String content;
    private Long teacherId;
    private Long groupId;
    private LocalDateTime createdAt;
    
    // For UI rendering
    private String groupName;
}