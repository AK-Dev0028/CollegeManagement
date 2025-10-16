package ProfessorService.com.example.service;


import ProfessorService.com.example.entity.Professor;
import ProfessorService.com.example.repository.ProfessorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ProfessorService {
    private final ProfessorRepository repo;
    public ProfessorService(ProfessorRepository repo){this.repo=repo;}
    public List<Professor> listAll(){return repo.findAll();}
    public Professor get(Long id){return repo.findById(id).orElse(null);}
    public Professor save(Professor p){return repo.save(p);}
    public void delete(Long id){repo.deleteById(id);}
}
