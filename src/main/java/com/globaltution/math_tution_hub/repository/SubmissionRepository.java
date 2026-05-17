package com.globaltution.math_tution_hub.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.globaltution.math_tution_hub.model.Submission;

@Repository
public class SubmissionRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int save(Submission submission) {
        String sql = "INSERT INTO submissions (homework_id, student_id, status) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql,
                submission.getHomeworkId(),
                submission.getStudentId(),
                submission.getStatus());
    }

    public int updateStatus(Long homeworkId, Long studentId, String status) {
        String sql = "UPDATE submissions SET status = ? WHERE homework_id = ? AND student_id = ?";
        return jdbcTemplate.update(sql, status, homeworkId, studentId);
    }

    public Submission findByHomeworkAndStudent(Long homeworkId, Long studentId) {
        String sql = "SELECT * FROM submissions WHERE homework_id = ? AND student_id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Submission.class), homeworkId, studentId);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public int countCompletedByStudent(Long studentId) {
        String sql = "SELECT COUNT(*) FROM submissions WHERE student_id = ? AND status = 'SUBMITTED'";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, studentId);
        return count != null ? count : 0;
    }

    public List<Submission> findRecentSubmissions(int limit) {
        String sql = "SELECT * FROM submissions WHERE status = 'SUBMITTED' ORDER BY submitted_at DESC LIMIT ?";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Submission.class), limit);
    }
    
    public int countSubmissionsForHomework(Long homeworkId) {
        String sql = "SELECT COUNT(*) FROM submissions WHERE homework_id = ? AND status = 'SUBMITTED'";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, homeworkId);
        return count != null ? count : 0;
    }
}
