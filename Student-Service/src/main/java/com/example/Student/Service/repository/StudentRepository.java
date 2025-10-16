package com.example.Student.Service.repository;
import com.example.Student.Service.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByAssignedProfessorId(Long profId);
}
