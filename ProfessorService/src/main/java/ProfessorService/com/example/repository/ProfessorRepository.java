package ProfessorService.com.example.repository;

import ProfessorService.com.example.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProfessorRepository extends JpaRepository<Professor, Long> {}
