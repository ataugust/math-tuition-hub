package com.globaltution.math_tution_hub.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.globaltution.math_tution_hub.model.Submission;
import com.globaltution.math_tution_hub.model.User;
import com.globaltution.math_tution_hub.repository.SubmissionRepository;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

    @Autowired
    private SubmissionRepository submissionRepository;

    @PostMapping("/{homeworkId}")
    public ResponseEntity<Map<String, Object>> toggleSubmission(@PathVariable Long homeworkId, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        Map<String, Object> response = new HashMap<>();

        if (user == null || !"STUDENT".equals(user.getRole())) {
            response.put("success", false);
            response.put("message", "Unauthorized");
            return ResponseEntity.status(401).body(response);
        }

        Submission existing = submissionRepository.findByHomeworkAndStudent(homeworkId, user.getId());
        if (existing == null) {
            Submission sub = new Submission();
            sub.setHomeworkId(homeworkId);
            sub.setStudentId(user.getId());
            sub.setStatus("SUBMITTED");
            submissionRepository.save(sub);
            response.put("status", "SUBMITTED");
        } else {
            String newStatus = "SUBMITTED".equals(existing.getStatus()) ? "PENDING" : "SUBMITTED";
            submissionRepository.updateStatus(homeworkId, user.getId(), newStatus);
            response.put("status", newStatus);
        }

        response.put("success", true);
        return ResponseEntity.ok(response);
    }
}
