package br.com.matheuspoli.gestaoescolar.controller;

import br.com.matheuspoli.gestaoescolar.model.Professor;
import br.com.matheuspoli.gestaoescolar.service.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/professores")
public class ProfessorController {

    @Autowired
    private ProfessorService service;

    @GetMapping
    public List<Professor> listarTodos() { return service.listarTodos(); }

    @PostMapping
    public Professor criar(@RequestBody Professor professor) {
        return service.salvar(professor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Professor> atualizar(@PathVariable Long id, @RequestBody Professor professor) {
        return service.buscarPorId(id).map(encontrado -> {
            encontrado.setNome(professor.getNome());
            encontrado.setCpf(professor.getCpf());
            encontrado.setEmail(professor.getEmail());
            encontrado.setEspecialidade(professor.getEspecialidade());
            // Endereço
            encontrado.setCep(professor.getCep());
            encontrado.setLogradouro(professor.getLogradouro());
            encontrado.setBairro(professor.getBairro());
            encontrado.setCidade(professor.getCidade());
            encontrado.setEstado(professor.getEstado());
            
            return ResponseEntity.ok().body(service.salvar(encontrado));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletar(@PathVariable Long id) {
        return service.buscarPorId(id).map(encontrado -> {
            service.deletar(id);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}