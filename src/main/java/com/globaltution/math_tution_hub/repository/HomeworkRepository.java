package com.globaltution.math_tution_hub.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.globaltution.math_tution_hub.model.Homework;

@Repository
public class HomeworkRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int save(Homework homework) {
        String sql = "INSERT INTO homeworks (title, description, image_url, teacher_id, due_date) VALUES (?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                homework.getTitle(),
                homework.getDescription(),
                homework.getImageUrl(),
                homework.getTeacherId(),
                homework.getDueDate());
    }

    public List<Homework> findAll() {
        String sql = "SELECT * FROM homeworks ORDER BY created_at DESC";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Homework.class));
    }
    
    public List<Homework> findUpcoming() {
        String sql = "SELECT * FROM homeworks WHERE due_date > CURRENT_TIMESTAMP ORDER BY due_date ASC LIMIT 5";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Homework.class));
    }
    
    public int countTotalHomeworks() {
        String sql = "SELECT COUNT(*) FROM homeworks";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class);
        return count != null ? count : 0;
    }
}
