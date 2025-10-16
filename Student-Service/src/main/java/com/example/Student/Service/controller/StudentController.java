package com.example.Student.Service.controller;

import com.example.Student.Service.dto.ProfessorDTO;
import com.example.Student.Service.entity.Student;
import com.example.Student.Service.feignclient.ProfessorFeignClient;
import com.example.Student.Service.service.StudentService;
import com.example.Student.Service.securityconfig.JwtUtil;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final ProfessorFeignClient professorClient;
    private final JwtUtil jwtUtil;

    public StudentController(StudentService studentService,
                             ProfessorFeignClient professorClient,
                             JwtUtil jwtUtil) {
        this.studentService = studentService;
        this.professorClient = professorClient;
        this.jwtUtil = jwtUtil;
    }

    // Dashboard
    @GetMapping
    public String dashboard(@RequestParam String token, Model model) {
        if (!jwtUtil.validateToken(token)) {
            return "redirect:http://localhost:8088/login";
        }

        model.addAttribute("students", studentService.listAll());
        model.addAttribute("student", new Student());

        List<ProfessorDTO> professors;
        try {
            professors = professorClient.getAll(token); // Pass token here
        } catch (Exception e) {
            professors = List.of();
        }
        model.addAttribute("professors", professors);
        model.addAttribute("token", token); // for Thymeleaf
        return "student-dashboard";
    }

    // Save
    @PostMapping
    public String save(@ModelAttribute Student student, @RequestParam String token) {
        if (!jwtUtil.validateToken(token)) {
            return "redirect:http://localhost:8088/login";
        }
        studentService.save(student);
        return "redirect:/students?token=" + token;
    }

    // Edit
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @RequestParam String token, Model model) {
        if (!jwtUtil.validateToken(token)) {
            return "redirect:http://localhost:8088/login";
        }
        model.addAttribute("student", studentService.get(id));
        model.addAttribute("students", studentService.listAll());

        List<ProfessorDTO> professors;
        try {
            professors = professorClient.getAll(token); // Pass token
        } catch (Exception e) {
            professors = List.of();
        }
        model.addAttribute("professors", professors);
        model.addAttribute("token", token);
        return "student-dashboard";
    }

    // Delete
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, @RequestParam String token) {
        if (!jwtUtil.validateToken(token)) {
            return "redirect:http://localhost:8088/login";
        }
        studentService.delete(id);
        return "redirect:/students?token=" + token;
    }

    // View assigned professor
    @GetMapping("/{id}/professor")
    public String viewProfessor(@PathVariable Long id, @RequestParam String token, Model model) {
        if (!jwtUtil.validateToken(token)) {
            return "redirect:http://localhost:8088/login";
        }

        Student student = studentService.get(id);
        ProfessorDTO professor = null;

        if (student != null && student.getAssignedProfessorId() != null) {
            try {
                // ✅ Must send Bearer token
                professor = professorClient.getById(student.getAssignedProfessorId(), "Bearer " + token);
            } catch (Exception e) {
                System.out.println("Error fetching professor: " + e.getMessage());
            }
        }

        model.addAttribute("professor", professor);
        model.addAttribute("token", token);
        return "view-professor";
    }
}
