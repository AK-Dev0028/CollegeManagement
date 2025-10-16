package com.example.Student.Service.service;

import com.example.Student.Service.entity.Student;
import com.example.Student.Service.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo){this.repo=repo;}
    public List<Student> listAll(){return repo.findAll();}
    public Student get(Long id){return repo.findById(id).orElse(null);}
    public Student save(Student s){return repo.save(s);}
    public void delete(Long id){repo.deleteById(id);}
    public List<Student> findByProfessorId(Long profId){ return repo.findByAssignedProfessorId(profId); }
}
