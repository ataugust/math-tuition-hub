package com.globaltution.math_tution_hub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.globaltution.math_tution_hub.model.Announcement;
import com.globaltution.math_tution_hub.model.User;
import com.globaltution.math_tution_hub.repository.GroupRepository;
import com.globaltution.math_tution_hub.service.AnnouncementService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/announcements")
public class AnnouncementController {

    @Autowired
    private AnnouncementService announcementService;

    @Autowired
    private GroupRepository groupRepository;

    // View all announcements (both roles)
    @GetMapping
    public String viewAnnouncements(Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        
        if ("STUDENT".equals(user.getRole())) {
            model.addAttribute("announcements", announcementService.getAnnouncementsForStudent(user.getId()));
        } else {
            model.addAttribute("announcements", announcementService.getAnnouncementsForTeacher(user.getId()));
        }
        
        return "announcements";
    }

    // Show create form (only teacher)
    @GetMapping("/new")
    public String showCreateForm(Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null || !"TEACHER".equals(user.getRole())) {
            return "redirect:/login";  // unauthorized
        }
        model.addAttribute("user", user);
        model.addAttribute("groups", groupRepository.findByTeacherId(user.getId()));
        return "announcement-form";
    }

    // Handle creation (POST)
    @PostMapping
    public String createAnnouncement(@RequestParam String title,
                                     @RequestParam String content,
                                     @RequestParam Long groupId,
                                     HttpSession session,
                                     RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null || !"TEACHER".equals(user.getRole())) {
            return "redirect:/login";
        }
        Announcement announcement = new Announcement();
        announcement.setTitle(title);
        announcement.setContent(content);
        announcement.setTeacherId(user.getId());
        announcement.setGroupId(groupId);
        announcementService.createAnnouncement(announcement);
        redirectAttributes.addFlashAttribute("message", "Announcement posted!");
        redirectAttributes.addFlashAttribute("messageType", "alert-success");
        return "redirect:/announcements";
    }
}