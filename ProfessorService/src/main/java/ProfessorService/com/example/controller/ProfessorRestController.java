package ProfessorService.com.example.controller;
import ProfessorService.com.example.entity.Professor;
import ProfessorService.com.example.service.ProfessorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/professors")
public class ProfessorRestController {

    private final ProfessorService service;

    public ProfessorRestController(ProfessorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Professor> getAll() {
        return service.listAll();
    }

    @GetMapping("/{id}")
    public Professor getById(@PathVariable Long id) {
        return service.get(id);
    }
}
