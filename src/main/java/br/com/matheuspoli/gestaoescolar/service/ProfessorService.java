package br.com.matheuspoli.gestaoescolar.service;

import br.com.matheuspoli.gestaoescolar.model.Professor;
import br.com.matheuspoli.gestaoescolar.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProfessorService {

    @Autowired
    private ProfessorRepository repository;
    
    @Autowired
    private ViaCepService viaCepService; 

    public List<Professor> listarTodos() { return repository.findAll(); }

    public Optional<Professor> buscarPorId(Long id) { return repository.findById(id); }

    public Professor salvar(Professor professor) {
        viaCepService.completarEndereco(professor); 
        return repository.save(professor);
    }

    public void deletar(Long id) { repository.deleteById(id); }
}