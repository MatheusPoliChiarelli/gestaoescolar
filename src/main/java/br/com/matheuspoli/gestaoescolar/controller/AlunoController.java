package br.com.matheuspoli.gestaoescolar.controller;

import br.com.matheuspoli.gestaoescolar.model.Aluno;
import br.com.matheuspoli.gestaoescolar.service.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController 
@RequestMapping("/api/alunos") 
public class AlunoController {

    @Autowired
    private AlunoService service;

    // GET
    @GetMapping
    public List<Aluno> listarTodos() {
        return service.listarTodos();
    }

    // GET por ID 
    @GetMapping("/{id}")
    public ResponseEntity<Aluno> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(aluno -> ResponseEntity.ok().body(aluno)) 
                .orElse(ResponseEntity.notFound().build());    
    }

    // POST
    @PostMapping
    public Aluno criar(@RequestBody Aluno aluno) {
        return service.salvar(aluno);
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<Aluno> atualizar(@PathVariable Long id, @RequestBody Aluno aluno) {
        return service.buscarPorId(id)
                .map(encontrado -> {
                    encontrado.setNome(aluno.getNome());
                    encontrado.setCpf(aluno.getCpf());
                    encontrado.setEmail(aluno.getEmail());
                    encontrado.setTelefone(aluno.getTelefone());
                    encontrado.setCep(aluno.getCep());
                    encontrado.setLogradouro(aluno.getLogradouro());
                    encontrado.setBairro(aluno.getBairro());
                    encontrado.setCidade(aluno.getCidade());
                    encontrado.setEstado(aluno.getEstado());
    
                    Aluno atualizado = service.salvar(encontrado);
                    return ResponseEntity.ok().body(atualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletar(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(encontrado -> {
                    service.deletar(id);
                    return ResponseEntity.noContent().build(); // Retorna 204 (Sem conteúdo, sucesso)
                })
                .orElse(ResponseEntity.notFound().build());
    }
}