package ProfessorService.com.example.controller;

import ProfessorService.com.example.entity.Professor;
import ProfessorService.com.example.service.ProfessorService;
import ProfessorService.com.example.securityconfig.JwtUtil;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/professors")
public class ProfessorController {

    private final ProfessorService service;
    private final JwtUtil jwtUtil;

    public ProfessorController(ProfessorService service, JwtUtil jwtUtil) {
        this.service = service;
        this.jwtUtil = jwtUtil;
    }

    // Thymeleaf Dashboard
    @GetMapping
    public String dashboard(@RequestParam String token, Model model) {
        if (!jwtUtil.validateToken(token)) {
            return "redirect:http://localhost:8088/login";
        }
        model.addAttribute("professors", service.listAll());
        model.addAttribute("professor", new Professor());
        model.addAttribute("token", token);
        return "professor-dashboard";
    }

    // Save/Update
    @PostMapping
    public String save(@ModelAttribute Professor p, @RequestParam String token) {
        if (!jwtUtil.validateToken(token)) {
            return "redirect:http://localhost:8088/login";
        }
        service.save(p);
        return "redirect:/professors?token=" + token;
    }

    // Edit
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @RequestParam String token, Model model) {
        if (!jwtUtil.validateToken(token)) {
            return "redirect:http://localhost:8088/login";
        }
        model.addAttribute("professor", service.get(id));
        model.addAttribute("professors", service.listAll());
        model.addAttribute("token", token);
        return "professor-dashboard";
    }

    // Delete
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, @RequestParam String token) {
        if (!jwtUtil.validateToken(token)) {
            return "redirect:http://localhost:8088/login";
        }
        service.delete(id);
        return "redirect:/professors?token=" + token;
    }

    // ===== JSON endpoints for Feign client =====

    @GetMapping("/api/professors")
    @ResponseBody
    public List<Professor> getAll(@RequestParam String token) {
        if (!jwtUtil.validateToken(token)) {
            throw new RuntimeException("Invalid token");
        }
        return service.listAll();
    }

    @GetMapping("/api/professors/{id}")
    @ResponseBody
    public Professor getById(@PathVariable Long id, @RequestParam String token) {
        if (!jwtUtil.validateToken(token)) {
            throw new RuntimeException("Invalid token");
        }
        return service.get(id);
    }
}
