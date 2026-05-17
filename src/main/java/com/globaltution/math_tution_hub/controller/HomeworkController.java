package com.globaltution.math_tution_hub.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.globaltution.math_tution_hub.model.Homework;
import com.globaltution.math_tution_hub.model.User;
import com.globaltution.math_tution_hub.repository.HomeworkRepository;
import com.globaltution.math_tution_hub.repository.SubmissionRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/homeworks")
public class HomeworkController {

    @Autowired
    private HomeworkRepository homeworkRepository;
    
    @Autowired
    private SubmissionRepository submissionRepository;

    @Value("${app.upload.dir:uploads}")
    private String uploadDir;

    @GetMapping
    public String viewHomeworks(Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        
        var homeworks = homeworkRepository.findAll();
        
        // Let's add submission status or counts for the UI view
        model.addAttribute("homeworks", homeworks);
        model.addAttribute("submissionRepository", submissionRepository); // To call methods in Thymeleaf (e.g. status)
        
        return "homeworks";
    }

    @PostMapping
    public String createHomework(@RequestParam String title,
                                 @RequestParam String description,
                                 @RequestParam(required = false) MultipartFile image,
                                 @RequestParam String dueDate, // Expected format: 2026-05-20T10:00
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null || !"TEACHER".equals(user.getRole())) {
            return "redirect:/login";
        }

        Homework homework = new Homework();
        homework.setTitle(title);
        homework.setDescription(description);
        homework.setTeacherId(user.getId());
        
        if (dueDate != null && !dueDate.isEmpty()) {
            homework.setDueDate(LocalDateTime.parse(dueDate));
        }

        if (image != null && !image.isEmpty()) {
            try {
                String fileName = StringUtils.cleanPath(image.getOriginalFilename());
                String uniqueFileName = UUID.randomUUID().toString() + "_" + fileName;
                Path uploadPath = Paths.get(uploadDir);

                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                Path filePath = uploadPath.resolve(uniqueFileName);
                Files.copy(image.getInputStream(), filePath);

                homework.setImageUrl("/uploads/" + uniqueFileName);
            } catch (IOException e) {
                redirectAttributes.addFlashAttribute("message", "Could not upload image: " + e.getMessage());
                redirectAttributes.addFlashAttribute("messageType", "alert-danger");
                return "redirect:/homeworks";
            }
        }

        homeworkRepository.save(homework);
        redirectAttributes.addFlashAttribute("message", "Homework assigned successfully!");
        redirectAttributes.addFlashAttribute("messageType", "alert-success");

        return "redirect:/homeworks";
    }
}
