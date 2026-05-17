package com.globaltution.math_tution_hub.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.globaltution.math_tution_hub.model.Group;
import com.globaltution.math_tution_hub.model.User;

@Repository
public class GroupRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public int save(Group group) {
        String sql = "INSERT INTO groups (name, teacher_id) VALUES (?, ?)";
        return jdbc.update(sql, group.getName(), group.getTeacherId());
    }

    public List<Group> findByTeacherId(Long teacherId) {
        String sql = "SELECT * FROM groups WHERE teacher_id = ? ORDER BY created_at DESC";
        return jdbc.query(sql, new BeanPropertyRowMapper<>(Group.class), teacherId);
    }

    public List<Group> findByStudentId(Long studentId) {
        String sql = "SELECT g.*, u.name as teacherName FROM groups g JOIN group_students gs ON g.id = gs.group_id JOIN users u ON g.teacher_id = u.id WHERE gs.student_id = ? ORDER BY g.created_at DESC";
        return jdbc.query(sql, new BeanPropertyRowMapper<>(Group.class), studentId);
    }

    public Group findById(Long id) {
        String sql = "SELECT * FROM groups WHERE id = ?";
        return jdbc.queryForObject(sql, new BeanPropertyRowMapper<>(Group.class), id);
    }

    public List<User> findStudentsInGroup(Long groupId) {
        String sql = "SELECT u.* FROM users u JOIN group_students gs ON u.id = gs.student_id WHERE gs.group_id = ?";
        return jdbc.query(sql, new BeanPropertyRowMapper<>(User.class), groupId);
    }

    public int addStudentToGroup(Long groupId, Long studentId) {
        String sql = "INSERT INTO group_students (group_id, student_id) VALUES (?, ?)";
        return jdbc.update(sql, groupId, studentId);
    }
    
    public boolean isStudentInGroup(Long groupId, Long studentId) {
        String sql = "SELECT COUNT(*) FROM group_students WHERE group_id = ? AND student_id = ?";
        Integer count = jdbc.queryForObject(sql, Integer.class, groupId, studentId);
        return count != null && count > 0;
    }
}
