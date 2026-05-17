package com.globaltution.math_tution_hub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.globaltution.math_tution_hub.model.User;
import com.globaltution.math_tution_hub.repository.AnnouncementRepository;
import com.globaltution.math_tution_hub.repository.HomeworkRepository;
import com.globaltution.math_tution_hub.repository.SubmissionRepository;
import com.globaltution.math_tution_hub.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private AnnouncementRepository announcementRepository;

    @Autowired
    private HomeworkRepository homeworkRepository;

    @Autowired
    private SubmissionRepository submissionRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public String viewDashboard(Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);

        if ("STUDENT".equals(user.getRole())) {
            model.addAttribute("recentAnnouncements", announcementRepository.findRecentForStudent(user.getId(), 5));
            model.addAttribute("upcomingHomeworks", homeworkRepository.findUpcoming());
            model.addAttribute("completedSubmissions", submissionRepository.countCompletedByStudent(user.getId()));
        } else if ("TEACHER".equals(user.getRole())) {
            model.addAttribute("totalStudents", userRepository.countStudents());
            model.addAttribute("totalAnnouncements", announcementRepository.countTotalAnnouncements());
            model.addAttribute("totalHomeworks", homeworkRepository.countTotalHomeworks());
            model.addAttribute("recentSubmissions", submissionRepository.findRecentSubmissions(5));
        }

        return "dashboard";
    }
}
