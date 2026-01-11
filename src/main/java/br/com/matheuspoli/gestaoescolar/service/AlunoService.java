package br.com.matheuspoli.gestaoescolar.service;

import br.com.matheuspoli.gestaoescolar.model.Aluno;
import br.com.matheuspoli.gestaoescolar.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service 
public class AlunoService {

    @Autowired // Injeção de Dependência
    private AlunoRepository repository;

    @Autowired                          
    private ViaCepService viaCepService;

    // Listar todos os alunos
    public List<Aluno> listarTodos() {
        return repository.findAll();
    }

    // Buscar aluno por ID
    public Optional<Aluno> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // Salvar (Agora com ViaCEP!)
    public Aluno salvar(Aluno aluno) {
        viaCepService.completarEndereco(aluno);
        return repository.save(aluno);
    }

    // Deletar aluno
    public void deletar(Long id) {
        repository.deleteById(id);
    }
}