package com.globaltution.math_tution_hub.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.globaltution.math_tution_hub.model.Announcement;
import com.globaltution.math_tution_hub.repository.AnnouncementRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AnnouncementService {

    @Autowired
    private AnnouncementRepository repo;

    public Announcement createAnnouncement(Announcement announcement) {
        repo.save(announcement);
        log.info("Announcement created: {}", announcement.getTitle());
        return announcement;
    }

    public List<Announcement> getAnnouncementsForStudent(Long studentId) {
        return repo.findForStudent(studentId);
    }

    public List<Announcement> getAnnouncementsForTeacher(Long teacherId) {
        return repo.findForTeacher(teacherId);
    }
}
