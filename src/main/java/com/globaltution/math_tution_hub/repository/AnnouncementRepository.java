package com.globaltution.math_tution_hub.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.globaltution.math_tution_hub.model.Announcement;

@Repository
public class AnnouncementRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public int save(Announcement a) {
        return jdbc.update(
            "INSERT INTO announcements (title, content, teacher_id, group_id) VALUES (?,?,?,?)",
            a.getTitle(), a.getContent(), a.getTeacherId(), a.getGroupId());
    }

    // All announcements – student view (only for enrolled groups)
    public List<Announcement> findForStudent(Long studentId) {
        String sql = "SELECT a.*, g.name as groupName, u.name as teacherName " +
                     "FROM announcements a " +
                     "JOIN groups g ON a.group_id = g.id " +
                     "JOIN group_students gs ON g.id = gs.group_id " +
                     "JOIN users u ON a.teacher_id = u.id " +
                     "WHERE gs.student_id = ? " +
                     "ORDER BY a.created_at DESC";
        return jdbc.query(sql, new BeanPropertyRowMapper<>(Announcement.class), studentId);
    }

    // For teacher to see only his/her announcements
    public List<Announcement> findForTeacher(Long teacherId) {
        String sql = "SELECT a.*, g.name as groupName " +
                     "FROM announcements a " +
                     "JOIN groups g ON a.group_id = g.id " +
                     "WHERE a.teacher_id = ? " +
                     "ORDER BY a.created_at DESC";
        return jdbc.query(sql, new BeanPropertyRowMapper<>(Announcement.class), teacherId);
    }

    public Announcement findById(Long id) {
        try {
            return jdbc.queryForObject(
                "SELECT * FROM announcements WHERE id = ?",
                new BeanPropertyRowMapper<>(Announcement.class), id);
        } catch (EmptyResultDataAccessException e) {
            return null;  // handle properly if needed
        }
    }

    public int countTotalAnnouncements() {
        String sql = "SELECT COUNT(*) FROM announcements";
        Integer count = jdbc.queryForObject(sql, Integer.class);
        return count != null ? count : 0;
    }

    public List<Announcement> findRecentForStudent(Long studentId, int limit) {
        String sql = "SELECT a.*, g.name as groupName, u.name as teacherName " +
                     "FROM announcements a " +
                     "JOIN groups g ON a.group_id = g.id " +
                     "JOIN group_students gs ON g.id = gs.group_id " +
                     "JOIN users u ON a.teacher_id = u.id " +
                     "WHERE gs.student_id = ? " +
                     "ORDER BY a.created_at DESC LIMIT ?";
        return jdbc.query(sql, new BeanPropertyRowMapper<>(Announcement.class), studentId, limit);
    }
}