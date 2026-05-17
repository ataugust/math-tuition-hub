package com.globaltution.math_tution_hub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.globaltution.math_tution_hub.model.Group;
import com.globaltution.math_tution_hub.model.User;
import com.globaltution.math_tution_hub.repository.GroupRepository;
import com.globaltution.math_tution_hub.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/groups")
public class GroupController {

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public String viewGroups(Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);

        if ("TEACHER".equals(user.getRole())) {
            model.addAttribute("groups", groupRepository.findByTeacherId(user.getId()));
        } else {
            model.addAttribute("groups", groupRepository.findByStudentId(user.getId()));
        }
        return "groups";
    }

    @PostMapping
    public String createGroup(@RequestParam String name, HttpSession session, RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null || !"TEACHER".equals(user.getRole())) {
            return "redirect:/login";
        }

        Group group = new Group();
        group.setName(name);
        group.setTeacherId(user.getId());
        groupRepository.save(group);

        redirectAttributes.addFlashAttribute("message", "Class group created successfully!");
        redirectAttributes.addFlashAttribute("messageType", "alert-success");
        return "redirect:/groups";
    }

    @GetMapping("/{id}")
    public String viewGroupDetails(@PathVariable Long id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }
        
        Group group = groupRepository.findById(id);
        if (group == null) {
            return "redirect:/groups";
        }

        model.addAttribute("user", user);
        model.addAttribute("group", group);
        model.addAttribute("groupStudents", groupRepository.findStudentsInGroup(id));
        
        if ("TEACHER".equals(user.getRole())) {
            // Provide list of all students to add
            List<User> allStudents = userRepository.findAllStudents();
            model.addAttribute("allStudents", allStudents);
        }

        return "group-details";
    }

    @PostMapping("/{id}/students")
    public String addStudentToGroup(@PathVariable Long id, @RequestParam Long studentId, HttpSession session, RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null || !"TEACHER".equals(user.getRole())) {
            return "redirect:/login";
        }

        // Avoid duplicates
        if (groupRepository.isStudentInGroup(id, studentId)) {
            redirectAttributes.addFlashAttribute("message", "Student is already in this group.");
            redirectAttributes.addFlashAttribute("messageType", "alert-warning");
        } else {
            groupRepository.addStudentToGroup(id, studentId);
            redirectAttributes.addFlashAttribute("message", "Student added successfully.");
            redirectAttributes.addFlashAttribute("messageType", "alert-success");
        }

        return "redirect:/groups/" + id;
    }
}
